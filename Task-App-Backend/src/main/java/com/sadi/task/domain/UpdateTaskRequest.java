package com.sadi.task.domain;

import com.sadi.task.domain.entity.TaskPriority;
import com.sadi.task.domain.entity.TaskStatus;

import java.time.LocalDate;

public  record UpdateTaskRequest(
        String title,
        String description,
        String location,
        LocalDate dueDate,
        TaskStatus status,
        TaskPriority priority
) {

}