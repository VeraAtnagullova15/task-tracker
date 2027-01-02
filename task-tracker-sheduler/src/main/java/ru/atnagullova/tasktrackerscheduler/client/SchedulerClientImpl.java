package ru.atnagullova.tasktrackerscheduler.client;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import ru.atnagullova.tasktrackerutil.dto.UserCredentialsDto;
import ru.atnagullova.tasktrackerutil.dto.UserReportPageResponseDto;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class SchedulerClientImpl implements SchedulerClient {

    private final RestClient restClient;

    @Value("${SCHEDULER_ADMIN_EMAIL}")
    private String schedulerEmail;

    @Value("${SCHEDULER_ADMIN_PASSWORD}")
    private String schedulerPassword;


    @Override
    public String authenticate() {

        UserCredentialsDto userCredentialsDto = new UserCredentialsDto(schedulerEmail, schedulerPassword);
        String authUri = "/auth/login";
        ResponseEntity<Void> response = restClient.post()
                .uri(authUri)
                .body(userCredentialsDto)
                .retrieve().toBodilessEntity();

        return response.getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
    }


    @Override
    public UserReportPageResponseDto getDailyReport(LocalDateTime from,
                                                    LocalDateTime to,
                                                    Pageable pageable,
                                                    String token) {

        String reportUri = "/reports";
        return restClient.get().uri(uriBuilder -> uriBuilder
                .path(reportUri)
                .queryParam("from", from)
                .queryParam("to", to)
                .queryParam("page", pageable.getPageNumber())
                .queryParam("size", pageable.getPageSize())
                .build())
                .header(HttpHeaders.AUTHORIZATION, token)
                .retrieve()
                .body(UserReportPageResponseDto.class);
    }
}
