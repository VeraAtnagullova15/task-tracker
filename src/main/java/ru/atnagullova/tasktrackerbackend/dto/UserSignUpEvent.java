package ru.atnagullova.tasktrackerbackend.dto;

public record UserSignUpEvent(String email, String title, String text) {
}
