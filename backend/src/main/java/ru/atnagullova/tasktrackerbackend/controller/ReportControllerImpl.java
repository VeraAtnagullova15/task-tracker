package ru.atnagullova.tasktrackerbackend.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import ru.atnagullova.tasktrackerbackend.service.ReportService;
import ru.atnagullova.tasktrackerutil.dto.UserReportPageResponseDto;

import java.time.LocalDateTime;

@RestController
@RequiredArgsConstructor
public class ReportControllerImpl implements ReportController {

    private final ReportService reportService;

    @Override
    public ResponseEntity<UserReportPageResponseDto> getDailyReport(LocalDateTime from,
                                                                    LocalDateTime to,
                                                                    Pageable pageable) {

        return ResponseEntity.ok(reportService.getDailyReport(from, to, pageable));
    }
}
