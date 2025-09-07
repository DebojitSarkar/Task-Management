package com.task.management.util;

import com.task.management.dto.TaskDto;
import com.task.management.entity.Task;
import org.springframework.stereotype.Component;

@Component
public class Mapper {
    public TaskDto mapToDto(Task task){
        return new TaskDto(task.getTaskId(), task.getTitle(), task.getDesc(), task.getStatus(), task.getStartDate(), task.getEndDate(), task.getUserId());
    }
    public Task mapToEntity(TaskDto task){
        return new Task(task.getTaskId(), task.getTitle(), task.getDesc(), task.getStatus(), task.getStartDate(), task.getEndDate(), task.getUserId());
    }
}
