package ru.atnagullova.tasktrackerbackend.service;

import org.springframework.security.core.Authentication;
import ru.atnagullova.tasktrackerbackend.dto.task_dto.UpdateTaskDto;
import ru.atnagullova.tasktrackerbackend.dto.task_dto.CreateTaskDto;
import ru.atnagullova.tasktrackerbackend.dto.task_dto.TaskResponseDto;

import java.util.List;

public interface TaskService {

    List<TaskResponseDto> getAllUserTasks(Authentication authentication);

    TaskResponseDto createTask(Authentication authentication, CreateTaskDto createTaskDto);

    TaskResponseDto updateTask(Authentication authentication, String id, UpdateTaskDto updateTaskDto);

    void deleteTask(Authentication authentication, String id);
}
