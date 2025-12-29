package com.utilities.taskManager.beans;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public class UpdateTaskStatusBody {

    @NotNull(message = "taskId cannot be Null")
    @NotEmpty(message = "taskId cannot be Empty")
    private int taskId;

    @NotNull(message = "taskStatus cannot be Null")
    @NotEmpty(message = "taskStatus cannot be Empty")
    private String taskStatus;


    public int getTaskId() {
        return taskId;
    }

    public void setTaskId(int taskId) {
        this.taskId = taskId;
    }

    public String getTaskStatus() {
        return taskStatus;
    }

    public void setTaskStatus(String taskStatus) {
        this.taskStatus = taskStatus;
    }
}
