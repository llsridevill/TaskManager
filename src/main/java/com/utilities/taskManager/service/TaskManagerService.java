package com.utilities.taskManager.service;

import com.utilities.taskManager.beans.AddRequestBody;
import com.utilities.taskManager.beans.TaskDetails;
import com.utilities.taskManager.beans.UpdateRequestBody;
import com.utilities.taskManager.beans.UpdateTaskStatusBody;
import com.utilities.taskManager.entity.TaskEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestBody;

import java.text.ParseException;
import java.util.Date;
import java.util.List;

@Component
public interface TaskManagerService {
    public TaskDetails addTask(AddRequestBody addRequest);

    public List<TaskEntity> getTasks(String dueDate);

    public TaskDetails deleteTask(int taskId);

    public TaskDetails updateTaskDetails(UpdateRequestBody updateRequestBody) throws ParseException;

    public TaskDetails updateTaskStatus(UpdateTaskStatusBody updateTaskStatusBody);
}
