package ru.atnagullova.tasktrackerbackend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import ru.atnagullova.tasktrackerbackend.config.security.CustomUserDetailsImpl;
import ru.atnagullova.tasktrackerbackend.dto.task_dto.CreateTaskDto;
import ru.atnagullova.tasktrackerbackend.dto.task_dto.TaskResponseDto;
import ru.atnagullova.tasktrackerbackend.dto.task_dto.UpdateTaskDto;
import ru.atnagullova.tasktrackerbackend.entity.Task;
import ru.atnagullova.tasktrackerbackend.entity.User;
import ru.atnagullova.tasktrackerbackend.exception.InvalidIdException;
import ru.atnagullova.tasktrackerbackend.exception.TaskNotFoundException;
import ru.atnagullova.tasktrackerbackend.mapper.TaskMapper;
import ru.atnagullova.tasktrackerbackend.repository.TaskRepository;
import ru.atnagullova.tasktrackerbackend.repository.UserRepository;
import ru.atnagullova.tasktrackerbackend.util.IdValidationUtil;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;

    @Override
    public List<TaskResponseDto> getAllUserTasks(Authentication authentication) {

        CustomUserDetailsImpl userDetails = getUserDetailsFromAuthentication(authentication);

        return TaskMapper.INSTANCE.toListTaskResponseDto(
                taskRepository.findAllByUser_Id(userDetails.getId()));
    }



    @Override
    public TaskResponseDto createTask(Authentication authentication, CreateTaskDto createTaskDto) {

        Task task = TaskMapper.INSTANCE.toTask(createTaskDto);
        CustomUserDetailsImpl userDetails = getUserDetailsFromAuthentication(authentication);
        assert userDetails != null;
        User user = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        task.setUser(user);
        taskRepository.save(task);

        return TaskMapper.INSTANCE.toTaskResponseDto(task);
    }

    @Override
    public TaskResponseDto updateTask(Authentication authentication, String id, UpdateTaskDto updateTaskDto) {

        Task task = getTaskByValidatedId(authentication, id);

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

    @Override
    public void deleteTask(Authentication authentication, String id) {

        Task task = getTaskByValidatedId(authentication, id);
        taskRepository.delete(task);
    }

    private Task getTaskByValidatedId(Authentication authentication, String id) {

        if (!IdValidationUtil.isIdValid(id)) {
            throw new InvalidIdException("Task id must be number");
        }

        Long idNumber = Long.valueOf(id);

        CustomUserDetailsImpl userDetails = getUserDetailsFromAuthentication(authentication);

        Optional<Task> taskOptional = taskRepository.findById(idNumber);
        if (taskOptional.isEmpty()) {
            throw new TaskNotFoundException("Task not found");
        }
        Task task = taskOptional.get();

        if (!isTaskBelongToUser(task, userDetails.getId())) {
            throw new TaskNotFoundException("Task not found");
        }

        return task;
    }

    private CustomUserDetailsImpl getUserDetailsFromAuthentication(Authentication authentication) {
        if (authentication == null ||
                !authentication.isAuthenticated() ||
                authentication.getPrincipal()instanceof AnonymousAuthenticationToken) {
            throw new UsernameNotFoundException("User is not authenticated");
        }
        return (CustomUserDetailsImpl) authentication.getPrincipal();
    }

    private boolean isTaskBelongToUser(Task task, long userId) {
        return task.getUser().getId() == userId;
    }
}
