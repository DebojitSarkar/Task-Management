package com.task.management.service;

import com.task.management.dto.TaskDto;
import com.task.management.entity.Task;
import com.task.management.exception.TaskException;
import com.task.management.repo.TaskRepo;
import com.task.management.util.Mapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class ITaskService implements TaskService{
    @Autowired
    TaskRepo taskRepo;
    @Autowired
    Mapper mapper;

    public TaskDto createTask(TaskDto taskDto){
        return mapper.mapToDto(taskRepo.save(mapper.mapToEntity(taskDto)));
    }

    @Override
    public TaskDto updateTask(TaskDto taskDto,Long taskId) {
        Task taskToUpdate = taskRepo.findById(taskId).orElseThrow(() -> new TaskException("Task not found", taskId, HttpStatus.NOT_FOUND));
        /*
        UPDATE
         */
        if(!taskDto.getDesc().isEmpty()){
            taskToUpdate.setDesc(taskDto.getDesc());
        }
        if(!taskDto.getTitle().isEmpty()){
            taskToUpdate.setTitle(taskDto.getTitle());
        }
        if(!taskDto.getStatus().isEmpty()){
            taskToUpdate.setStatus(taskDto.getStatus());
        }
        if(taskDto.getStatus().equals("CLOSE")){
            taskToUpdate.setEndDate(Instant.now().toString());
        }
        if(taskDto.getStatus().equals("OPEN")){
            taskToUpdate.setEndDate(null);
        }
        return mapper.mapToDto(taskRepo.save(taskToUpdate));

    }

    @Override
    public String deleteTask(Long taskId) {
        taskRepo.findById(taskId).orElseThrow(()->new TaskException("Task not found",taskId, HttpStatus.NOT_FOUND));
        taskRepo.deleteById(taskId);
        return "Deleted: "+taskId;
    }

    @Override
    public TaskDto getTaskById(Long taskId) {
        Task taskGetId = taskRepo.findById(taskId).orElseThrow(() -> new TaskException("Task not found", taskId, HttpStatus.NOT_FOUND));
        return mapper.mapToDto(taskGetId);
    }

    @Override
    public List<TaskDto> getAllTask() {
        List<Task> allTask = taskRepo.findAll();
        List<TaskDto> allTaskDto = new ArrayList<>();
        for(Task current : allTask){
            allTaskDto.add(mapper.mapToDto(current));
        }
        return allTaskDto;
    }

    @Override
    public List<TaskDto> getAllTaskByUserId(String userId) {
        return taskRepo.findAllTaskByUserId(userId).stream().map(e->mapper.mapToDto(e)).toList();

    }

    @Override
    public List<TaskDto> getAllTaskByUserIdAndStatus(String userId, String status) {
        return taskRepo.findAllTaskByUserIdAndStatus(userId, status).stream().map(e->mapper.mapToDto(e)).toList();
    }

}
