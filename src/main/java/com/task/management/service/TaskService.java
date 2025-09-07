package com.task.management.service;

import com.task.management.dto.TaskDto;

import java.util.List;

public interface TaskService {
    TaskDto createTask(TaskDto taskDto);
    TaskDto updateTask(TaskDto taskDto, Long taskId);
    String deleteTask(Long taskId);
    TaskDto getTaskById(Long taskId);
    List<TaskDto> getAllTask();
    List<TaskDto> getAllTaskByUserId(String userId);
    List<TaskDto> getAllTaskByUserIdAndStatus(String userId,String status);
}
