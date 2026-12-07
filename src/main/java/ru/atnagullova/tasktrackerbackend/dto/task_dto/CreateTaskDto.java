package ru.atnagullova.tasktrackerbackend.dto.task_dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateTaskDto(

        @NotBlank
        @Size(min = 3, max = 255)
        String header,
        String description) {
}
