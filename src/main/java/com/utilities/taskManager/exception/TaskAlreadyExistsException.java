package com.utilities.taskManager.exception;

public class TaskAlreadyExistsException extends RuntimeException {

    private String taskName;

    public TaskAlreadyExistsException(String taskName) {
        this.taskName=taskName;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }
}
