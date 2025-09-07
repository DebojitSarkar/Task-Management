package com.task.management.controller;

import com.task.management.dto.TaskDto;
import com.task.management.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/tasks")
public class TaskController {

    @Autowired
    TaskService taskService;
    @PostMapping
    public ResponseEntity<TaskDto> createTask(@RequestBody TaskDto inputDto){
        return new ResponseEntity<>(taskService.createTask(inputDto), HttpStatus.CREATED);
    }
    @PatchMapping(path = "/{taskId}")
    public ResponseEntity<TaskDto> updateTask(@RequestBody TaskDto inputDto,@PathVariable("taskId")Long taskId){
        return new ResponseEntity<>(taskService.updateTask(inputDto,taskId), HttpStatus.OK);
    }
    @DeleteMapping(path ="/{taskId}")
    public ResponseEntity<String> deleteTask(@PathVariable("taskId") Long taskId){
        return new ResponseEntity<>(taskService.deleteTask(taskId),HttpStatus.OK);
    }
    @GetMapping(path ="/{taskId}")
    public ResponseEntity<TaskDto> getTaskById(@PathVariable("taskId") Long taskId){
        return new ResponseEntity<>(taskService.getTaskById(taskId),HttpStatus.OK);
    }
    @GetMapping
    public ResponseEntity<List<TaskDto>> getAllTask(){
        return new ResponseEntity<>(taskService.getAllTask(),HttpStatus.OK);
    }
    @GetMapping(path = "?userId={userId}")
    public ResponseEntity<List<TaskDto>> getAllTaskByUserId(@PathVariable("userId") String userId){
        return new ResponseEntity<>(taskService.getAllTaskByUserId(userId),HttpStatus.OK);
    }
    @GetMapping(path = "?userId={userId}&status={status}")
    public ResponseEntity<List<TaskDto>> getAllTaskByUserIdAndStatus(@PathVariable("userId") String userId, @PathVariable("status") String status){
        return new ResponseEntity<>(taskService.getAllTaskByUserIdAndStatus(userId,status),HttpStatus.OK);
    }
}
