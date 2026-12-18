package ru.atnagullova.tasktrasckeremailsender.event_handler;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import ru.atnagullova.kafka_event.UserSignUpEvent;

@Component
@KafkaListener(topics = "${KAFKA_TOPIC}")
@Slf4j
public class EventHandler {

    @KafkaHandler
    public void handleEvents(UserSignUpEvent userSignUpEvent) {
        log.info("Received event with title {}", userSignUpEvent.title());
        log.info("Received event with email {}", userSignUpEvent.email());
    }
}
