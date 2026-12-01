package ru.atnagullova.tasktrackerbackend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.atnagullova.tasktrackerbackend.dto.task_dto.CreateTaskDto;
import ru.atnagullova.tasktrackerbackend.dto.task_dto.TaskResponseDto;

import java.util.List;

@RequestMapping("/tasks")
public interface TaskController {

    @GetMapping()
    ResponseEntity<List<TaskResponseDto>> getAllUserTasks();


    @PostMapping()
    ResponseEntity<TaskResponseDto> createTask(@RequestBody CreateTaskDto createTaskDto);
}
