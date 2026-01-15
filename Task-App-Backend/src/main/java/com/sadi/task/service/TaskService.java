package com.sadi.task.service;

import com.sadi.task.domain.CreateTaskRequest;
import com.sadi.task.domain.UpdateTaskRequest;
import com.sadi.task.domain.entity.Task;

import java.util.List;
import java.util.UUID;

public interface TaskService {

    Task createTask(CreateTaskRequest createTaskRequest);

    List<Task> getTasks();

    Task updateTask(UUID taskId, UpdateTaskRequest updateTaskRequest);

    void deleteTask(UUID taskId);
}
