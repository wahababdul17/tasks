package com.example.TaskManagement.dto;

import com.example.TaskManagement.Enum.Priority;

public class ResponceDTO {
    public String title;
    public String description;
    public Priority priority;
    public boolean completed;

    public ResponceDTO(String title, String description, Priority priority, boolean completed) {
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.completed = completed;
    }
}