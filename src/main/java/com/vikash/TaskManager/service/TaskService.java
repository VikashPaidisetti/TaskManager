package com.vikash.TaskManager.service;

import com.vikash.TaskManager.dto.TaskCreateRequest;
import com.vikash.TaskManager.model.Task;
import com.vikash.TaskManager.model.User;
import com.vikash.TaskManager.repository.TaskRepository;
import com.vikash.TaskManager.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    // Create task
    public Task createTask(TaskCreateRequest req, Long userId) {
        Task task = new Task();
        task.setTitle(req.getTitle());
        task.setDescription(req.getDescription());

        // Optional: associate with user
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        task.setUser(user);

        return taskRepository.save(task);
    }

    // Get all tasks
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // Get tasks by user
    public List<Task> getTasksByUser(Long userId) {
        return taskRepository.findByUserId(userId);
    }

    // Delete task
    public void deleteTask(Long taskId) {
        taskRepository.deleteById(taskId);
    }

    // Update task
    public Task updateTask(Long taskId, TaskCreateRequest req) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        task.setTitle(req.getTitle());
        task.setDescription(req.getDescription());
        return taskRepository.save(task);
    }
}
