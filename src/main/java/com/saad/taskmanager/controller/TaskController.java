package com.saad.taskmanager.controller;

import com.saad.taskmanager.dto.TaskRequest;
import com.saad.taskmanager.dto.TaskResponse;
import com.saad.taskmanager.service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController
{
    private final TaskService taskService;

    public TaskController(TaskService taskService)
    {
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<TaskResponse> createTask(@RequestBody TaskRequest request)
    {
        return ResponseEntity.ok(taskService.createTask(request));
    }

    @GetMapping("/my")
    public ResponseEntity<List<TaskResponse>> getMyTasks()
    {
        return ResponseEntity.ok(taskService.getMyTasks());
    }

    @GetMapping("/all")
    public ResponseEntity<List<TaskResponse>> getAllTasks()
    {
        return ResponseEntity.ok(taskService.getAllTasks());
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTask(@PathVariable Long id, @RequestBody TaskRequest request)
    {
        return ResponseEntity.ok(taskService.updateTask(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTask(@PathVariable Long id)
    {
        taskService.deleteTask(id);
        return ResponseEntity.ok("Task deleted successfully");
    }
}