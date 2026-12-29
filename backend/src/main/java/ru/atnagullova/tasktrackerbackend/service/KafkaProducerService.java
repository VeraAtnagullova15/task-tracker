package ru.atnagullova.tasktrackerbackend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import ru.atnagullova.tasktrackerutil.kafka_event.UserSignUpEvent;

@Service
@RequiredArgsConstructor
public class KafkaProducerService {

    private final KafkaTemplate<String, UserSignUpEvent> kafkaTemplate;

    @Value("${KAFKA_TOPIC}")
    private String topic;

    public void sendUserSignUpEvent(UserSignUpEvent event) {

        kafkaTemplate.send(topic, event.email(), event);
    }
}
