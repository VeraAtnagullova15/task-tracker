package ru.atnagullova.tasktrackerbackend.service;


import org.springframework.data.domain.Pageable;
import ru.atnagullova.tasktrackerutil.dto.UserReportPageResponseDto;

import java.time.LocalDateTime;

public interface ReportService {

    UserReportPageResponseDto getDailyReport(LocalDateTime from, LocalDateTime to, Pageable pageable);


}
