package com.sadi.task.domain.dto;

import com.sadi.task.domain.entity.TaskPriority;
import com.sadi.task.domain.entity.TaskStatus;

import java.time.LocalDate;
import java.util.UUID;

public record TaskDto(
        UUID ID,
        String title,
        String description,
        String location,
        LocalDate dueDate,
        TaskPriority taskPriority   ,
        TaskStatus taskStatus
) {

}
