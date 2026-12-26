package ru.atnagullova.tasktrasckeremailsender.event_handler;

import exception.RetryableException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.mail.MailAuthenticationException;
import org.springframework.mail.MailParseException;
import org.springframework.mail.MailPreparationException;
import org.springframework.mail.MailSendException;
import org.springframework.messaging.MessagingException;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import ru.atnagullova.kafka_event.UserSignUpEvent;
import ru.atnagullova.tasktrasckeremailsender.dto.EmailToSendDto;
import ru.atnagullova.tasktrasckeremailsender.service.EmailSenderService;

import java.net.ConnectException;
import java.net.SocketTimeoutException;

@Component
@KafkaListener(topics = "${KAFKA_TOPIC}")
@Slf4j
@RequiredArgsConstructor
public class EventHandler {

    private final EmailSenderService emailSenderService;

    @KafkaHandler
    public void handleEvents(UserSignUpEvent userSignUpEvent) {
        try {
            log.info("Received event with title {}", userSignUpEvent.title());
            log.info("Received event with email {}", userSignUpEvent.email());

            EmailToSendDto emailToSendDto = new EmailToSendDto(userSignUpEvent.email(),
                    userSignUpEvent.title(), userSignUpEvent.text());

            emailSenderService.sendEmail(emailToSendDto);
        } catch (MailSendException | MessagingException | ResourceAccessException retryable) {
            log.error("RetryableException", retryable.getCause());
            throw new RetryableException(retryable.getCause());
        } catch (HttpClientErrorException | HttpServerErrorException | MailAuthenticationException |
                MailParseException | MailPreparationException nonRetryable) {
            log.error("NonRetryableException", nonRetryable.getCause());
            throw new RetryableException(nonRetryable.getCause());
        } catch (Exception e) {
            log.error("Unexpected error", e.getCause());
            throw new RetryableException(e.getCause());
        }
    }
}
