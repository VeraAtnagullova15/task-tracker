package ru.atnagullova.tasktrackerutil.dto;

import jakarta.validation.constraints.NotBlank;

public record UserCredentialsDto(

        @NotBlank
        String email,

        @NotBlank
        String password) {
}
