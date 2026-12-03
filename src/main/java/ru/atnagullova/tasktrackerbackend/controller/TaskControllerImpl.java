package ru.atnagullova.tasktrackerbackend.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import ru.atnagullova.tasktrackerbackend.dto.task_dto.CreateTaskDto;
import ru.atnagullova.tasktrackerbackend.dto.task_dto.TaskResponseDto;
import ru.atnagullova.tasktrackerbackend.dto.task_dto.UpdateTaskDto;
import ru.atnagullova.tasktrackerbackend.service.TaskService;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class TaskControllerImpl implements TaskController {

    private final TaskService taskService;

    @Override
    public ResponseEntity<List<TaskResponseDto>> getAllUserTasks() {
        
        List<TaskResponseDto> tasks = taskService.getAllUserTasks();

        return ResponseEntity.ok(tasks);
    }

    @Override
    public ResponseEntity<TaskResponseDto> createTask(CreateTaskDto createTaskDto) {
        return new ResponseEntity<>(taskService.createTask(createTaskDto), HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<TaskResponseDto> updateTask(long id, UpdateTaskDto updateTaskDto) {
        return ResponseEntity.ok(taskService.updateTask(id, updateTaskDto));
    }
}
