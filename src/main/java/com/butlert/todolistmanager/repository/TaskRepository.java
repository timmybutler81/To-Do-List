package com.butlert.todolistmanager.repository;

import com.butlert.todolistmanager.entity.Task;

import java.util.List;
import java.util.Optional;

public interface TaskRepository {

    public Task addTask(Task taskToAdd);

    public boolean deleteTask(Integer id);

    public List<Task> getAllTasks();

    public Optional<Task> findTaskById(Integer id);
}
