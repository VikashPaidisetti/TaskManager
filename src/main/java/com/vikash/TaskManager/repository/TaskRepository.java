package com.vikash.TaskManager.repository;

import com.vikash.TaskManager.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    // Optional: get tasks by user
    List<Task> findByUserId(Long userId);
}
