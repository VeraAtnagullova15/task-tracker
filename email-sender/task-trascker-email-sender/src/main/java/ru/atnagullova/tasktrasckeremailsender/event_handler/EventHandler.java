package ru.atnagullova.tasktrasckeremailsender.event_handler;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import ru.atnagullova.kafka_event.UserSignUpEvent;
import ru.atnagullova.tasktrasckeremailsender.dto.EmailToSendDto;
import ru.atnagullova.tasktrasckeremailsender.service.EmailSenderService;

@Component
@KafkaListener(topics = "${KAFKA_TOPIC}")
@Slf4j
@RequiredArgsConstructor
public class EventHandler {

    private final EmailSenderService emailSenderService;

    @KafkaHandler
    public void handleEvents(UserSignUpEvent userSignUpEvent) {
        log.info("Received event with title {}", userSignUpEvent.title());
        log.info("Received event with email {}", userSignUpEvent.email());

        EmailToSendDto emailToSendDto = new EmailToSendDto(userSignUpEvent.email(),
                userSignUpEvent.title(), userSignUpEvent.text());

        emailSenderService.sendEmail(emailToSendDto);
    }
}
