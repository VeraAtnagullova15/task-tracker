package ru.atnagullova.tasktrackerbackend.dto.user_dto;

import jakarta.validation.constraints.NotBlank;

public record UserCredentialsDto(

        @NotBlank
        String email,

        @NotBlank
        String password) {
}
