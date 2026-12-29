package com.example.TaskManagement.service;

import com.example.TaskManagement.dto.RequestDTO;
import com.example.TaskManagement.dto.ResponceDTO;
import com.example.TaskManagement.entity.Task;
import com.example.TaskManagement.exception.TaskNotFoundException;
import com.example.TaskManagement.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService (TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public ResponceDTO createTask(RequestDTO requestDTO){
        Task task =new Task();
        task.setTitle(requestDTO.getTitle());
        task.setDescription(requestDTO.getDescription());
        task.setPriority(requestDTO.getPriority());
        task.setCompleted(false);
        task.setCreatedAt(java.time.LocalDateTime.now());

        Task savedTask = taskRepository.save(task);

        return mapToResponseDTO(savedTask);
    }

    private ResponceDTO mapToResponseDTO(Task task) {
        return new ResponceDTO(
                task.getTitle(),
                task.getDescription(),
                task.getPriority()
                ,task.getCompleted()
        );
    }

    public List<Task> getTasks() {
        return taskRepository.findAll();
    }


    public ResponceDTO completeTask(Long id) throws TaskNotFoundException {
        Task task = taskRepository.findById(id).
                orElseThrow(() -> new TaskNotFoundException(id));
        task.setCompleted(true);
        return mapToResponseDTO(taskRepository.save(task));
    }

    public void deleteTask(Long id) throws TaskNotFoundException {
        if (!taskRepository.existsById(id)) {
            throw new TaskNotFoundException(id);
        }

        taskRepository.deleteById(id);
    }

}
