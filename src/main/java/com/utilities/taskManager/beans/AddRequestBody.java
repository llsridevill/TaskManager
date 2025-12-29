package com.utilities.taskManager.beans;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class AddRequestBody {

    @NotNull(message = "taskName is Mandatory")
    @NotEmpty(message = "taskName cannot be Empty")
    private String taskName;

    @NotNull(message = "taskDueDate cannot be Null")
    @NotEmpty(message = "taskDueDate cannot be Empty")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate taskDueDate;

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public LocalDate getTaskDueDate() {
        return taskDueDate;
    }

    public void setTaskDueDate(LocalDate taskDueDate) {
        this.taskDueDate = taskDueDate;
    }
}
