package ru.atnagullova.tasktrasckeremailsender.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import ru.atnagullova.tasktrasckeremailsender.dto.EmailToSendDto;

@Service
@RequiredArgsConstructor
public class EmailSenderService {

    private final JavaMailSender javaMailSender;
    @Value(value = "${MAIL_FROM_ADDRESS}")
    private String fromAddress;


    public void sendEmail(EmailToSendDto email) {

        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setFrom(fromAddress);
        mailMessage.setTo(email.emailAddress());
        mailMessage.setSubject(email.emailSubject());
        mailMessage.setText(email.emailBody());

        javaMailSender.send(mailMessage);
    }

}
