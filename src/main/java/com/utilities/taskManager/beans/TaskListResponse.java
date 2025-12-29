package com.utilities.taskManager.beans;

import com.utilities.taskManager.entity.TaskEntity;

import java.util.List;

public class TaskListResponse {

    private String message;
    private List<TaskEntity> taskList;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<TaskEntity> getTaskList() {
        return taskList;
    }

    public void setTaskList(List<TaskEntity> taskList) {
        this.taskList = taskList;
    }
}
