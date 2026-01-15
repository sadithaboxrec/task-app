package com.sadi.task.exception;

import java.util.UUID;

public class TasksNotFoundException extends RuntimeException {


    private final UUID id;

    public TasksNotFoundException(UUID id) {

        super("Task with id " + id + " not found");

        this.id = id;
    }
    public UUID getId() {
        return id;
    }

}
