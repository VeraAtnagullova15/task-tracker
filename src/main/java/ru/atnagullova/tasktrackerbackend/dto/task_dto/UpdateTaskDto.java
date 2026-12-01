package ru.atnagullova.tasktrackerbackend.dto.task_dto;

public record UpdateTaskDto(Long id, String header, String description, boolean done) {
}
