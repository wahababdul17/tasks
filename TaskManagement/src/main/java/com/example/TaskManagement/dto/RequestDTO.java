package com.example.TaskManagement.dto;


import com.example.TaskManagement.Enum.Priority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Setter;

@Setter
public class RequestDTO {
    @NotBlank(message = "Name is required")
    private String title;
    @NotBlank(message = "Description is required")
    private String description;
    @NotNull(message = "Priority is required")
    private Priority priority;

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Priority getPriority() {
        return priority;
    }
}
