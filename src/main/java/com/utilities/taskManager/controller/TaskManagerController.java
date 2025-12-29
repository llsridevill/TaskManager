package com.utilities.taskManager.controller;

import com.utilities.taskManager.beans.*;
import com.utilities.taskManager.entity.TaskEntity;
import com.utilities.taskManager.service.TaskManagerService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.util.Date;
import java.util.List;

@RestController
public class TaskManagerController {

    private final TaskManagerService taskManagerService;

    public TaskManagerController(TaskManagerService taskManagerService) {
        this.taskManagerService = taskManagerService;
    }

    @PostMapping(value="/api/addTask")
    public ResponseEntity<TaskResponse> addTask(@Validated @RequestBody AddRequestBody addRequest)
    {
        try {
            TaskDetails taskDetails = taskManagerService.addTask(addRequest);

            TaskResponse taskResponse = new TaskResponse();
            taskResponse.setTaskDetails(taskDetails);
            taskResponse.setMessage("TASK ADDED SUCCESFULLY");
            return new ResponseEntity<TaskResponse>(taskResponse, HttpStatus.CREATED);

        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }

    }

    @GetMapping(value = "/api/getTasks")
    public ResponseEntity<TaskListResponse> getTasks(@RequestParam  @DateTimeFormat(pattern = "yyyy-MM-dd") String dueDate){

        try {
            List<TaskEntity> taskList = taskManagerService.getTasks(dueDate);
            TaskListResponse taskListResponse = new TaskListResponse();
            taskListResponse.setMessage("TASKS RETRIEVED SUCCESSFULLY");
            taskListResponse.setTaskList(taskList);

            return new ResponseEntity<TaskListResponse>(taskListResponse, HttpStatus.OK);

        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }


    }

    @DeleteMapping(value="/api/deleteTask")
    public ResponseEntity<TaskResponse> deleteTask(@RequestParam int taskId){

        try {

            TaskDetails deletedTaskDetails = taskManagerService.deleteTask(taskId);
            TaskResponse taskResponse = new TaskResponse();
            taskResponse.setMessage("TASK SUCCESSFULLY DELETED");
            taskResponse.setTaskDetails(deletedTaskDetails);
            return new ResponseEntity<>(taskResponse, HttpStatus.OK);
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    @PutMapping(value="/api/updateTaskDetails")
    public ResponseEntity<TaskResponse> updateTaskDetails(@RequestBody UpdateRequestBody updateRequestBody){

        try {
            TaskDetails taskDetails = taskManagerService.updateTaskDetails(updateRequestBody);
            TaskResponse taskResponse = new TaskResponse();
            taskResponse.setTaskDetails(taskDetails);
            taskResponse.setMessage("SUCCESSFULLY UPDATED TASK DETAILS");
            return new ResponseEntity<>(taskResponse, HttpStatus.OK);
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }

    }

    @PutMapping(value = "/api/UpdateTaskStatus")
    public ResponseEntity<TaskResponse> updateTaskStatus(@RequestBody UpdateTaskStatusBody updateTaskStatusBody){

        try {
            TaskDetails taskDetails = taskManagerService.updateTaskStatus(updateTaskStatusBody);
            TaskResponse taskResponse = new TaskResponse();
            taskResponse.setMessage("SUCCESSFULLY UPDATED TASK STATUS");
            taskResponse.setTaskDetails(taskDetails);

            return new ResponseEntity<>(taskResponse, HttpStatus.OK);
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }


    }
}
