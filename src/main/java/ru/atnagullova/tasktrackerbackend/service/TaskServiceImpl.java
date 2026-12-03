package ru.atnagullova.tasktrackerbackend.service;

import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import ru.atnagullova.tasktrackerbackend.config.security.CustomUserDetailsImpl;
import ru.atnagullova.tasktrackerbackend.dto.task_dto.CreateTaskDto;
import ru.atnagullova.tasktrackerbackend.dto.task_dto.TaskResponseDto;
import ru.atnagullova.tasktrackerbackend.dto.task_dto.UpdateTaskDto;
import ru.atnagullova.tasktrackerbackend.entity.Task;
import ru.atnagullova.tasktrackerbackend.entity.User;
import ru.atnagullova.tasktrackerbackend.exception.TaskNotFoundException;
import ru.atnagullova.tasktrackerbackend.mapper.TaskMapper;
import ru.atnagullova.tasktrackerbackend.repository.TaskRepository;
import ru.atnagullova.tasktrackerbackend.repository.UserRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    @Override
    public List<TaskResponseDto> getAllUserTasks() {

        CustomUserDetailsImpl userDetails = getUserDetailsFromAuthentication();

        return TaskMapper.INSTANCE.toListTaskResponseDto(
                taskRepository.findAllByUser_Id(userDetails.getId()));
    }



    @Override
    public TaskResponseDto createTask(CreateTaskDto createTaskDto) {

        Task task = TaskMapper.INSTANCE.toTask(createTaskDto);
        CustomUserDetailsImpl userDetails = getUserDetailsFromAuthentication();
        assert userDetails != null;
        User user = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        task.setUser(user);
        taskRepository.save(task);

        return TaskMapper.INSTANCE.toTaskResponseDto(task);
    }

    @Override
    public TaskResponseDto updateTask(long id, UpdateTaskDto updateTaskDto) {

        CustomUserDetailsImpl userDetails = getUserDetailsFromAuthentication();

        Optional<Task> taskOptional = taskRepository.findById(id);
        if (taskOptional.isEmpty()) {
            throw new TaskNotFoundException("Task not found");
        }
        Task task = taskOptional.get();

        if (!isTaskBelongToUser(task, userDetails.getId())) {
            throw new TaskNotFoundException("Task not found");
        }

        if (!updateTaskDto.header().equals(task.getHeader())) {
            task.setHeader(updateTaskDto.header());
        }
        if (!updateTaskDto.description().equals(task.getDescription())) {
            task.setDescription(updateTaskDto.description());
        }
        if (updateTaskDto.done() != task.isDone()) {
            if (updateTaskDto.done() && !task.isDone()) {
                task.setDone(true);
                task.setWhenTaskDone(LocalDateTime.now());
            } else if (!updateTaskDto.done() && task.isDone()) {
                task.setDone(false);
                task.setWhenTaskDone(null);
            }
        }
        taskRepository.save(task);

        return TaskMapper.INSTANCE.toTaskResponseDto(task);
    }

    private @Nullable CustomUserDetailsImpl getUserDetailsFromAuthentication() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return (CustomUserDetailsImpl) authentication.getPrincipal();
    }

    private boolean isTaskBelongToUser(Task task, long userId) {

        return task.getUser().getId() == userId;
    }
}
