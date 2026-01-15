package com.sadi.task.domain.dto;

import com.sadi.task.domain.entity.TaskPriority;
import com.sadi.task.domain.entity.TaskStatus;
import jakarta.annotation.Nullable;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDate;

public record UpdateTaskRequestDto(
            @NotBlank(message = "ERROR_TITLE")
            @Length(min = 1, max = 255, message = "ERROR_TITLE")
        String title,
        @Length(max=1000,message = "ERROR_DESCRIPTION")
        @Nullable
        String description,
        @Nullable
        @Length(max = 100,message = "ERROR_LOCATION")
        String location,
        @Nullable
        @FutureOrPresent(message="ERROR_DUE_DATE")
        LocalDate dueDate,
        @NotNull(message = "ERROR_PRIORITY")
        TaskPriority priority,
        @NotNull(message = "ERROR_STATUS")
        TaskStatus status
) {
    private static final String ERROR_TITLE =
            "Title must have maximum length of 255 characters";

    private static final String ERROR_DESCRIPTION =
            " maximum length of 1000 characters";

    private static final String ERROR_LOCATION  =
            " maximum length of 100 characters";

    private static final String ERROR_DUE_DATE =
            " Date should be from Future or Present";

    private static final String ERROR_PRIORITY=
            "Task Priority Must Be Provided";

    private static final String ERROR_STATUS=
            "Task Status Must Be Provided";
}
