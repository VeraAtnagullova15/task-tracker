package ru.atnagullova.tasktrackerbackend.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import ru.atnagullova.tasktrackerbackend.dto.task_dto.CreateTaskDto;
import ru.atnagullova.tasktrackerbackend.dto.task_dto.TaskResponseDto;
import ru.atnagullova.tasktrackerbackend.dto.task_dto.UpdateTaskDto;

import java.util.List;

@RequestMapping("/tasks")
public interface TaskController {

    @GetMapping()
    ResponseEntity<List<TaskResponseDto>> getAllUserTasks(Authentication authentication);


    @PostMapping()
    ResponseEntity<TaskResponseDto> createTask(Authentication authentication,
                                               @Valid @RequestBody CreateTaskDto createTaskDto);

    @PatchMapping("/{id}")
    ResponseEntity<TaskResponseDto> updateTask(Authentication authentication,
                                               @PathVariable @NotBlank String id,
                                               @Valid @RequestBody UpdateTaskDto updateTaskDto);

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteTask(Authentication authentication,
                                    @PathVariable @NotBlank String id);
}
