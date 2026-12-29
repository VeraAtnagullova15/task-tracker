package ru.atnagullova.tasktrackerutil.dto;

import java.util.List;

public record UserReportPageResponseDto(List<UserReportResponseDto> userReports, int totalPage, boolean isLastPage) {
}
