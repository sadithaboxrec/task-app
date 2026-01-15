package com.sadi.task.mapper;

import com.sadi.task.domain.CreateTaskRequest;
import com.sadi.task.domain.UpdateTaskRequest;
import com.sadi.task.domain.dto.CreateTaskRequestDto;
import com.sadi.task.domain.dto.TaskDto;
import com.sadi.task.domain.dto.UpdateTaskRequestDto;
import com.sadi.task.domain.entity.Task;

public interface TaskMapper {

    CreateTaskRequest fromDto(CreateTaskRequestDto dto);

    UpdateTaskRequest fromDto(UpdateTaskRequestDto dto);

    TaskDto toDto(Task task);
}
