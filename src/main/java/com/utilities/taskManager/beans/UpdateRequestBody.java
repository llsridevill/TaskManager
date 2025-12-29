package com.utilities.taskManager.beans;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.Date;

public class UpdateRequestBody {

    @NotNull(message = "taskId cannot be Null")
    @NotEmpty(message = "taskId cannot be Empty")
    private int taskId;

    @NotNull(message = "taskName cannot be Null")
    @NotEmpty(message = "taskName cannot be Empty")
    private String taskName;

    @NotNull(message = "taskDueDate cannot be Null")
    @NotEmpty(message = "taskDueDate cannot be Empty")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate taskDueDate;

    @NotNull(message = "taskStatus cannot be Null")
    @NotEmpty(message = "taskStatus cannot be Empty")
    private String taskStatus;

    public LocalDate getTaskDueDate() {
        return taskDueDate;
    }

    public void setTaskDueDate(LocalDate taskDueDate) {
        this.taskDueDate = taskDueDate;
    }

    public int getTaskId() {
        return taskId;
    }

    public void setTaskId(int taskId) {
        this.taskId = taskId;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }


    public String getTaskStatus() {
        return taskStatus;
    }

    public void setTaskStatus(String taskStatus) {
        this.taskStatus = taskStatus;
    }
}
