package service;

import org.springframework.data.domain.Pageable;
import ru.atnagullova.tasktrackerutil.dto.UserReportPageResponseDto;
import ru.atnagullova.tasktrackerutil.dto.UserReportResponseDto;

import java.time.LocalDateTime;
import java.util.List;

public interface SchedulerService {

    final static int PAGE_SIZE = 5;

    List<UserReportResponseDto> getDailyReport();

    LocalDateTime getFromPeriod();

    LocalDateTime getToPeriod();

    Pageable getPageable(int page);

}
