package ru.atnagullova.tasktrackerbackend.dto.user_dto;

public record UserSignUpDto(String email, String password, String confirmPassword) {
}
