package ru.atnagullova.tasktrackerbackend.dto.task_dto;

public record TaskResponseDto(long id, String header, String description, boolean done) {
}
