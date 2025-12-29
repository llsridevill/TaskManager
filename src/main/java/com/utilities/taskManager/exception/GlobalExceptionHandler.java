package com.utilities.taskManager.exception;

import com.utilities.taskManager.beans.TaskResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(TaskAlreadyExistsException.class)
    public ResponseEntity<TaskResponse> handleTasksAlreadyExists(TaskAlreadyExistsException e){

        String message = "The Task - " +e.getTaskName() + " Already Exists!";
        TaskResponse taskResponse = new TaskResponse();
        taskResponse.setMessage(message);

        return new ResponseEntity<>(taskResponse, HttpStatus.CONFLICT);

    }

    @ExceptionHandler(RecordNotFoundException.class)
    public ResponseEntity<TaskResponse> handleRecordNotFound(RecordNotFoundException e){

        String message = "The Task with ID - "+e.getTaskId() + " Does Not Exist!!";
        TaskResponse taskResponse = new TaskResponse();
        taskResponse.setMessage(message);

        return new ResponseEntity<>(taskResponse, HttpStatus.NOT_FOUND);
    }

}
