package ru.atnagullova.tasktrackerbackend.controller;

import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.atnagullova.tasktrackerutil.dto.UserReportPageResponseDto;

import java.time.LocalDateTime;
@RequestMapping("/reports")
public interface ReportController {

    @GetMapping
    ResponseEntity<UserReportPageResponseDto> getDailyReport(@RequestParam @NotNull LocalDateTime from,
                                                             @RequestParam @NotNull LocalDateTime to,
                                                             Pageable pageable);
}
