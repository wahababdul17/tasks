package com.example.TaskManagement.exception;

public class TaskNotFoundException extends Exception {
    public TaskNotFoundException(Long id) {
        super("Task not found with ID: " + id);
    }
}
