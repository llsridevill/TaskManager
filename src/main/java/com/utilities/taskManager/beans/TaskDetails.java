package com.utilities.taskManager.beans;

import java.time.LocalDate;
import java.util.Date;

public class TaskDetails {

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

    private String taskName;
    private LocalDate taskDueDate;

}
