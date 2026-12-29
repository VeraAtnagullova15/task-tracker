package ru.atnagullova.tasktrackerutil.dto;

import java.util.List;

public record UserReportResponseDto(String email, List<TaskReportResponseDto> completedTasks,
                                    List<TaskReportResponseDto> uncompletedTasks) {
}
