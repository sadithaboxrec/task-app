package com.sadi.task.domain;


import com.sadi.task.domain.entity.TaskPriority;


import java.time.LocalDate;

public record CreateTaskRequest(
    String title,
    String description,
    String location,
    LocalDate dueDate,
    TaskPriority priority
    ){



}
