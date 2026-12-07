package ru.atnagullova.tasktrackerbackend.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import ru.atnagullova.tasktrackerbackend.dto.task_dto.CreateTaskDto;
import ru.atnagullova.tasktrackerbackend.dto.task_dto.TaskResponseDto;
import ru.atnagullova.tasktrackerbackend.entity.Task;

import java.util.List;

@Mapper
public interface TaskMapper {

    TaskMapper INSTANCE = Mappers.getMapper(TaskMapper.class);

    TaskResponseDto toTaskResponseDto(Task task);

    List<TaskResponseDto> toListTaskResponseDto(List<Task> tasks);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "done", constant = "false")
    @Mapping(target = "whenTaskDone", ignore = true)
    @Mapping(target = "user", ignore = true)
    Task toTask(CreateTaskDto createTaskDto);
}
