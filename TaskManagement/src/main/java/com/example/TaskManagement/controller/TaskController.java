package com.example.TaskManagement.controller;

import com.example.TaskManagement.dto.RequestDTO;
import com.example.TaskManagement.dto.ResponceDTO;
import com.example.TaskManagement.entity.Task;
import com.example.TaskManagement.exception.TaskNotFoundException;
import com.example.TaskManagement.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/get")
    public ResponseEntity<List<Task>> getTasks() {
        List<Task> tasks = taskService.getTasks();
        return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(tasks);
    }

    @PostMapping("/create")
    public ResponseEntity<ResponceDTO> createTask(@Valid @RequestBody RequestDTO requestDTO) {
        ResponceDTO createdTask = taskService.createTask(requestDTO);
        return ResponseEntity.status(HttpStatusCode.valueOf(201)).body(createdTask);
    }

    @PatchMapping("/{id}/complete")
    public ResponseEntity<ResponceDTO> completeTask(@PathVariable Long id) throws TaskNotFoundException {
        if (id == null || id <= 0) {
            return ResponseEntity.status(HttpStatusCode.valueOf(404)).body(null);
        }
        ResponceDTO completedTask = taskService.completeTask(id);
        return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(completedTask);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) throws TaskNotFoundException {
        if (id == null || id <= 0) {
            return ResponseEntity.status(HttpStatusCode.valueOf(404)).body(null);
        }
        taskService.deleteTask(id);
        return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(null);
    }
}
