package ru.atnagullova.tasktrackerutil.kafka_event;

public record UserSignUpEvent(String email, String title, String text) {
}
