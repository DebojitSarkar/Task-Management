package com.task.management.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(TaskException.class)
    public ResponseEntity<Map<String, Object>> handler(TaskException taskException){
        Map<String, Object> response = new HashMap<>();
        response.put("Failed", true);
        response.put("Timestamp", Instant.now());
        response.put("Reason", taskException.getMessage());
        return new ResponseEntity<>(response, taskException.getHttpStatus());
    }
}
