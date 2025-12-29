package com.utilities.taskManager.service;

import com.utilities.taskManager.beans.*;
import com.utilities.taskManager.entity.TaskEntity;
import com.utilities.taskManager.exception.RecordNotFoundException;
import com.utilities.taskManager.exception.TaskAlreadyExistsException;
import com.utilities.taskManager.repository.TaskManagerRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;

@Component
public class TaskManagerServiceImpl implements TaskManagerService{

    @Autowired
    private final TaskManagerRepo taskManagerRepo;

    public TaskManagerServiceImpl(TaskManagerRepo taskManagerRepo) {
        this.taskManagerRepo = taskManagerRepo;
    }

    @Override
    @Transactional(rollbackOn = Exception.class)
    public TaskDetails addTask(AddRequestBody addRequest) {

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String formattedDateTime = LocalDateTime.now().format(formatter);
            LocalDateTime currentDate = LocalDateTime.parse(formattedDateTime, formatter);

            TaskEntity taskEntity = new TaskEntity();
            taskEntity.setTaskStatus("Incomplete");
            taskEntity.setCreatedDate(currentDate);
            taskEntity.setLastUpdated(currentDate);
            taskEntity.setTaskName(addRequest.getTaskName());
            taskEntity.setTaskDueDate(addRequest.getTaskDueDate());
            taskManagerRepo.save(taskEntity);

            TaskDetails taskDetails = new TaskDetails();
            taskDetails.setTaskName(addRequest.getTaskName());
            taskDetails.setTaskDueDate(addRequest.getTaskDueDate());

            return taskDetails;

    }

    @Override
    public List<TaskEntity> getTasks(String dueDate) {
        List<TaskEntity> taskList = taskManagerRepo.getTasksByDueDate(dueDate);
        return taskList;
    }

    @Override
    @Transactional(rollbackOn = Exception.class)
    public TaskDetails deleteTask(int taskId) {
        TaskEntity taskDetails = taskManagerRepo.findById(taskId).orElse(null);
        if(taskDetails != null) {
            taskManagerRepo.deleteById(taskId);
            TaskDetails deletedTaskDetails = new TaskDetails();
            deletedTaskDetails.setTaskName(taskDetails.getTaskName());
            deletedTaskDetails.setTaskDueDate(taskDetails.getTaskDueDate());
            return deletedTaskDetails;
        }
        else{
            throw new RecordNotFoundException(taskId);
        }

    }

    @Override
    @Transactional(rollbackOn = Exception.class)
    public TaskDetails updateTaskDetails(UpdateRequestBody updateRequestBody) throws ParseException {

        TaskEntity taskToBeUpdated = taskManagerRepo.findById(updateRequestBody.getTaskId()).orElse(null);
        if(taskToBeUpdated != null){

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String formattedDateTime = LocalDateTime.now().format(formatter);
            LocalDateTime currentDate = LocalDateTime.parse(formattedDateTime, formatter);

            taskToBeUpdated.setTaskName(updateRequestBody.getTaskName());
            taskToBeUpdated.setTaskDueDate(updateRequestBody.getTaskDueDate());
            taskToBeUpdated.setTaskStatus(updateRequestBody.getTaskStatus());
            taskToBeUpdated.setLastUpdated(currentDate);

            taskManagerRepo.save(taskToBeUpdated);

            TaskDetails taskDetails = new TaskDetails();
            taskDetails.setTaskDueDate(updateRequestBody.getTaskDueDate());
            taskDetails.setTaskName(updateRequestBody.getTaskName());

            return taskDetails;
        }
        else{
            throw new RecordNotFoundException(updateRequestBody.getTaskId());
        }
    }

    @Override
    @Transactional(rollbackOn = Exception.class)
    public TaskDetails updateTaskStatus(UpdateTaskStatusBody updateTaskStatusBody) {

        TaskEntity taskToBeUpdated = taskManagerRepo.findById(updateTaskStatusBody.getTaskId()).orElse(null);
        if(taskToBeUpdated != null){
            taskToBeUpdated.setTaskStatus(updateTaskStatusBody.getTaskStatus());
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String formattedDateTime = LocalDateTime.now().format(formatter);
            LocalDateTime currentDate = LocalDateTime.parse(formattedDateTime, formatter);
            taskToBeUpdated.setLastUpdated(currentDate);

            taskManagerRepo.save(taskToBeUpdated);

            TaskDetails taskDetails = new TaskDetails();
            taskDetails.setTaskName(taskToBeUpdated.getTaskName());
            taskDetails.setTaskDueDate(taskToBeUpdated.getTaskDueDate());

            return taskDetails;
        }
        else{
            throw new RecordNotFoundException(updateTaskStatusBody.getTaskId());
        }

    }


}
