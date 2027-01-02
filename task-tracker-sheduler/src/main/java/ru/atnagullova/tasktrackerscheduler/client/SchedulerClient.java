package ru.atnagullova.tasktrackerscheduler.client;

import org.springframework.data.domain.Pageable;
import ru.atnagullova.tasktrackerutil.dto.UserCredentialsDto;
import ru.atnagullova.tasktrackerutil.dto.UserReportPageResponseDto;

import java.time.LocalDateTime;

public interface SchedulerClient {

    String authenticate();

    UserReportPageResponseDto getDailyReport(LocalDateTime from,
                                             LocalDateTime to,
                                             Pageable pageable,
                                             String token);

}
