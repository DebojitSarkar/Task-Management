package com.task.management.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

public class TaskException extends RuntimeException{
    private String message;
    private Long taskId;
    @Getter
    private HttpStatus httpStatus;

    public TaskException(String message, Long taskId, HttpStatus httpStatus) {
        super("For task: "+taskId +" "+message);
        this.message = message;
        this.taskId = taskId;
        this.httpStatus = httpStatus;
    }
}
