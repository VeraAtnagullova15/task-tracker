package ru.atnagullova.tasktrackerbackend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import ru.atnagullova.tasktrackerbackend.entity.Task;
import ru.atnagullova.tasktrackerbackend.entity.User;
import ru.atnagullova.tasktrackerbackend.repository.TaskRepository;
import ru.atnagullova.tasktrackerbackend.repository.UserRepository;
import ru.atnagullova.tasktrackerutil.dto.TaskReportResponseDto;
import ru.atnagullova.tasktrackerutil.dto.UserReportPageResponseDto;
import ru.atnagullova.tasktrackerutil.dto.UserReportResponseDto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements ReportService {

    private final UserRepository userRepository;
    private final TaskRepository taskRepository;

    @Override
    public UserReportPageResponseDto getDailyReport(LocalDateTime from, LocalDateTime to, Pageable pageable) {

        Page<User> users = userRepository.findAll(pageable);
        List<Long> userIds = getUserIds(users);

        if (userIds.isEmpty()) {
            return new UserReportPageResponseDto(List.of(), users.getTotalPages(), users.isLast());
        }

        List<Task> tasks = taskRepository.findTasksForReport(userIds, from, to);
        Map<Long, List<TaskReportResponseDto>> completedTasks = new HashMap<>();
        Map<Long, List<TaskReportResponseDto>> uncompletedTasks = new HashMap<>();

        for (Task task : tasks) {
            if (task.isDone()) {
                completedTasks.computeIfAbsent(task.getUser().getId(),
                        id -> new ArrayList<>())
                        .add(new TaskReportResponseDto(task.getId(), task.getHeader(), task.getDescription()));
            } else {
                uncompletedTasks.computeIfAbsent(task.getUser().getId(),
                        id -> new ArrayList<>())
                        .add(new TaskReportResponseDto(task.getId(), task.getHeader(), task.getDescription()));
            }
        }

        List<UserReportResponseDto> userReports = createUserReports(users, completedTasks, uncompletedTasks);

        return new UserReportPageResponseDto(userReports, users.getTotalPages(), users.isLast());
    }

    private List<UserReportResponseDto> createUserReports(Page<User> users, Map<Long, List<TaskReportResponseDto>> completedTasks, Map<Long, List<TaskReportResponseDto>> uncompletedTasks) {
        List<UserReportResponseDto> userReports = new ArrayList<>();
        for (User user : users) {
            List<TaskReportResponseDto> completed = completedTasks.getOrDefault(user.getId(), new ArrayList<>());
            List<TaskReportResponseDto> uncompleted = uncompletedTasks.getOrDefault(user.getId(), new ArrayList<>());

            UserReportResponseDto userReportResponseDto =
                    new UserReportResponseDto(user.getEmail(), completed, uncompleted);
            userReports.add(userReportResponseDto);
        }
        return userReports;
    }

    private List<Long> getUserIds(Page<User> users) {
        List<Long> userIds = new ArrayList<>();
        for (User user : users) {
            userIds.add(user.getId());
        }
        return userIds;
    }

}
