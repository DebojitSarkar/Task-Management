package com.task.management.repo;

import com.task.management.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepo extends JpaRepository<Task , Long> {
    List<Task> findAllTaskByUserId(String userId);
    List<Task> findAllTaskByUserIdAndStatus(String userId,String status);
}
