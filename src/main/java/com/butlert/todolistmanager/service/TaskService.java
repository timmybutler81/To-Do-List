package com.butlert.todolistmanager.service;

import com.butlert.todolistmanager.dto.TaskDTO;
import com.butlert.todolistmanager.entity.Task;
import com.butlert.todolistmanager.repository.TaskRepositoryImpl;
import com.butlert.todolistmanager.utils.TaskConverter;
import com.butlert.todolistmanager.utils.Validator;

import java.util.List;

public class TaskService {

    private final TaskRepositoryImpl taskRepository;
    private final Validator validator;

    public TaskService(TaskRepositoryImpl taskRepository, Validator validator) {
        this.taskRepository = taskRepository;
        this.validator = validator;
    }

    public Task addTask(TaskDTO taskDTO) {
        Task entity = TaskConverter.toNewEntity(taskDTO);

        if (!validator.validateTask(entity)) {
            throw new IllegalArgumentException("Task Validation Failed");
        }

        return taskRepository.addTask(entity);
    }

    public boolean deleteTask(Integer id) {
        if (id == null) {
            throw new IllegalArgumentException("Task cannot be empty");
        }
        return taskRepository.deleteTask(id);
    }

    public List<TaskDTO> getAllTasks() {
        return taskRepository.getAllTasks().stream()
                .map(TaskConverter::toDTO)
                .toList();
    }
}