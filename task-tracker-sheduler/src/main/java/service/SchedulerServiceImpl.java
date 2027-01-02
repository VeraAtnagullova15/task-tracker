package service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Pageable;
import ru.atnagullova.tasktrackerscheduler.client.SchedulerClient;
import ru.atnagullova.tasktrackerutil.dto.UserReportPageResponseDto;
import ru.atnagullova.tasktrackerutil.dto.UserReportResponseDto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SchedulerServiceImpl implements SchedulerService {

    private final SchedulerClient schedulerClient;

    @Override
    public List<UserReportResponseDto> getDailyReport() {

        int page = 0;
        LocalDateTime to = getToPeriod();
        LocalDateTime from = getFromPeriod();
        String token = schedulerClient.authenticate();
        UserReportPageResponseDto pageResponseDto;
        List<UserReportResponseDto> userReports = new ArrayList<>();

        do {
            Pageable pageable = getPageable(page);
            pageResponseDto = schedulerClient.getDailyReport(from, to,pageable, token);
            page += 1;
            userReports.addAll(pageResponseDto.userReports());
        } while (!pageResponseDto.isLastPage());

        return userReports;
    }

    @Override
    public LocalDateTime getFromPeriod() {
        LocalDateTime today = getToPeriod();

        return today.minusDays(1);
    }

    @Override
    public LocalDateTime getToPeriod() {
        return LocalDate.now().atStartOfDay();
    }

    @Override
    public Pageable getPageable(int page) {
        return PageRequest.of(page, PAGE_SIZE);
    }
}
