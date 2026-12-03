package ru.atnagullova.tasktrackerbackend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.atnagullova.tasktrackerbackend.dto.task_dto.CreateTaskDto;
import ru.atnagullova.tasktrackerbackend.dto.task_dto.TaskResponseDto;
import ru.atnagullova.tasktrackerbackend.dto.task_dto.UpdateTaskDto;

import java.util.List;

@RequestMapping("/tasks")
public interface TaskController {

    @GetMapping()
    ResponseEntity<List<TaskResponseDto>> getAllUserTasks();


    @PostMapping()
    ResponseEntity<TaskResponseDto> createTask(@RequestBody CreateTaskDto createTaskDto);

    @PatchMapping("/{id}")
    ResponseEntity<TaskResponseDto> updateTask(@PathVariable long id,
                                               @RequestBody UpdateTaskDto updateTaskDto);
}
