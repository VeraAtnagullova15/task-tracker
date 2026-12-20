package ru.atnagullova.tasktrasckeremailsender.dto;


public record EmailToSendDto(String emailAddress, String emailSubject, String emailBody) {
}
