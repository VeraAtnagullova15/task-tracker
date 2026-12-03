package ru.atnagullova.tasktrackerbackend.service;

import ru.atnagullova.tasktrackerbackend.dto.task_dto.UpdateTaskDto;
import ru.atnagullova.tasktrackerbackend.dto.task_dto.CreateTaskDto;
import ru.atnagullova.tasktrackerbackend.dto.task_dto.TaskResponseDto;

import java.util.List;

public interface TaskService {

    List<TaskResponseDto> getAllUserTasks();

    TaskResponseDto createTask(CreateTaskDto createTaskDto);

    TaskResponseDto updateTask(long id, UpdateTaskDto updateTaskDto);
}
