package com.sadi.task.controller;

import com.sadi.task.domain.dto.ErrorDto;
import com.sadi.task.exception.TasksNotFoundException;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.UUID;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(value = { MethodArgumentNotValidException.class })
    public ResponseEntity<ErrorDto> handleValidationException(MethodArgumentNotValidException ex) {

      String errorMessage=  ex.getBindingResult().getFieldErrors().stream()
                .findFirst()
                .map(DefaultMessageSourceResolvable::getDefaultMessage)
                .orElse("Validation Failed");

      ErrorDto errorDto = new ErrorDto(errorMessage);
      return new ResponseEntity<>(errorDto, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(value = { TasksNotFoundException.class })
    public ResponseEntity<ErrorDto> handleTaskNotFoundException(TasksNotFoundException ex) {

        UUID taskNotFound=ex.getId();
        String errorMsg="Task with id "+taskNotFound+" not found";
        ErrorDto errorDto = new ErrorDto(errorMsg);

        return new ResponseEntity<>(errorDto, HttpStatus.BAD_REQUEST);
    }

}
