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
import ru.atnagullova.tasktrackerbackend.mapper.TaskMapper;
import ru.atnagullova.tasktrackerbackend.repository.TaskRepository;
import ru.atnagullova.tasktrackerbackend.repository.UserRepository;

import java.util.List;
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
        User user = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        task.setUser(user);
        taskRepository.save(task);

        return TaskMapper.INSTANCE.toTaskResponseDto(task);
    }

    @Override
    public TaskResponseDto updateTask(UpdateTaskDto updateTaskDto) {
        return null;
    }

    private @Nullable CustomUserDetailsImpl getUserDetailsFromAuthentication() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return (CustomUserDetailsImpl) authentication.getPrincipal();
    }
}
