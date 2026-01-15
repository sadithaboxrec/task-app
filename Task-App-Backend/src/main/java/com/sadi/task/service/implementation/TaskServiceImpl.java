package com.sadi.task.service.implementation;

import com.sadi.task.domain.CreateTaskRequest;
import com.sadi.task.domain.UpdateTaskRequest;
import com.sadi.task.domain.entity.Task;
import com.sadi.task.domain.entity.TaskStatus;
import com.sadi.task.exception.TasksNotFoundException;
import com.sadi.task.repository.TaskRepository;
import com.sadi.task.service.TaskService;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public Task createTask(CreateTaskRequest createTaskRequest) {
        Instant instant = Instant.now();

        Task task = new Task(
                null,
                createTaskRequest.title(),
                createTaskRequest.description(),
                createTaskRequest.location(),
                createTaskRequest.dueDate(),
                TaskStatus.OPEN,
                createTaskRequest.priority(),
                Instant.now(),
                Instant.now()
        );
        return taskRepository.save(task);
    }

    @Override
    public List<Task> getTasks() {
        return taskRepository.findAll(Sort.by(Sort.Direction.ASC, "created"));

    }

    @Override
    public Task updateTask(UUID taskId, UpdateTaskRequest updateTaskRequest) {
       Task task= taskRepository.findById(taskId).
                orElseThrow(()->new TasksNotFoundException(taskId));

       task.setTitle(updateTaskRequest.title());
       task.setDescription(updateTaskRequest.description());
       task.setLocation(updateTaskRequest.location());
       task.setDueDate(updateTaskRequest.dueDate());
       task.setStatus(updateTaskRequest.status());
       task.setPriority(updateTaskRequest.priority());
       task.setUpdated(Instant.now());
       return taskRepository.save(task);
    }

    @Override
    public void deleteTask(UUID taskId) {
        taskRepository.deleteById(taskId);
    }


}
