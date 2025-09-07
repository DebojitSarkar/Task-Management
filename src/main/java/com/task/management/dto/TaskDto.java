package com.task.management.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TaskDto {
    private Long taskId;
    private String title;
    private String desc;
    private String status;
    private String startDate;
    private String endDate;
    private String userId;
}
