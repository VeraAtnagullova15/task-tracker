package ru.atnagullova.tasktrackerbackend.dto.user_dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UserSignUpDto(

        @NotBlank
        @Size(min = 9, message = "Email couldn't be less than 9 characters")
        @Pattern(regexp = "^[^\\s@]+@[^\\s@]+\\.[^\\s@]{2,}$", message = "Invalid email")
        String email,

        @NotBlank
        @Size(min = 5, max = 64, message = "Password must be between 5 and 64 characters")
        String password,

        @NotBlank
        @Size(min = 5, max = 64, message = "Password must be between 5 and 64 characters")
        String confirmPassword) {
}
