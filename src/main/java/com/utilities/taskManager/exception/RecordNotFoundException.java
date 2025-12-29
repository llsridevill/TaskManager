package com.utilities.taskManager.exception;

public class RecordNotFoundException extends RuntimeException{

    private int taskId;

    public int getTaskId() {
        return taskId;
    }

    public void setTaskId(int taskId) {
        this.taskId = taskId;
    }

    public RecordNotFoundException(int taskId) {
        this.taskId = taskId;
    }
}
