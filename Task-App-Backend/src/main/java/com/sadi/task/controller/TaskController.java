package com.sadi.task.controller;

import com.sadi.task.domain.CreateTaskRequest;
import com.sadi.task.domain.UpdateTaskRequest;
import com.sadi.task.domain.dto.CreateTaskRequestDto;
import com.sadi.task.domain.dto.TaskDto;
import com.sadi.task.domain.dto.UpdateTaskRequestDto;
import com.sadi.task.domain.entity.Task;
import com.sadi.task.mapper.TaskMapper;
import com.sadi.task.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(path="/api/v1/tasks")
public class TaskController {

    private final TaskService taskService;
    private final TaskMapper taskMapper;


    public TaskController(TaskService taskService, TaskMapper taskMapper) {
        this.taskService = taskService;
        this.taskMapper = taskMapper;
    }

    @PostMapping
    public ResponseEntity<TaskDto> createTask(
        @Valid @RequestBody CreateTaskRequestDto createTaskRequestDto)
    {
        CreateTaskRequest createTaskRequest = taskMapper.fromDto(createTaskRequestDto);
        Task task= taskService.createTask(createTaskRequest);
        TaskDto createdtdto = taskMapper.toDto(task);
        return new ResponseEntity<>(createdtdto, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TaskDto>> getTasks() {
        List<Task> tasks = taskService.getTasks();
        List<TaskDto> taskDtos=tasks.stream().map(taskMapper::toDto).toList();
        return ResponseEntity.ok(taskDtos);
    }

    @PutMapping("/{taskId}")
    public ResponseEntity<TaskDto> updateTask(
            @PathVariable UUID taskId,
            @Valid @RequestBody UpdateTaskRequestDto updateTaskRequestDto
    ) {
        UpdateTaskRequest updateTaskRequest =taskMapper.fromDto(updateTaskRequestDto);
        Task task =taskService.updateTask(taskId, updateTaskRequest);
        TaskDto taskDto = taskMapper.toDto(task);

        return new ResponseEntity<>(taskDto, HttpStatus.OK);
    }

    @DeleteMapping("/{taskId}")
    public ResponseEntity<Void> deleteTask(@PathVariable UUID taskId){
        taskService.deleteTask(taskId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
