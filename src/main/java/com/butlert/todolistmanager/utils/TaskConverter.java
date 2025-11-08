package com.butlert.todolistmanager.utils;

import com.butlert.todolistmanager.dto.TaskDTO;
import com.butlert.todolistmanager.entity.Task;
import com.butlert.todolistmanager.entity.TaskCategory;

public class TaskConverter {

    public static Task toNewEntity(TaskDTO dto) {
        if (dto == null) return null;

        Task task = new Task();
        task.setTaskName(dto.getTaskName());
        task.setComplete(dto.getComplete());
        task.setInsDate(dto.getInsDate());
        task.setDueDate(dto.getDueDate());

        if (dto.getCategoryId() != null) {
            TaskCategory cat = new TaskCategory();
            cat.setId(dto.getCategoryId());
            task.setTaskCategory(cat);
        } else {
            task.setTaskCategory(null);
        }

        return task;
    }

    public static TaskDTO toDTO(Task entity) {
        if (entity == null) return null;

        Integer categoryId = null;
        String categoryName = null;

        if (entity.getTaskCategory() != null) {
            categoryId = entity.getTaskCategory().getId();
            categoryName = entity.getTaskCategory().getTaskDescription();
        }

        TaskDTO dto = new TaskDTO(
                categoryId,
                categoryName,
                entity.getTaskName(),
                entity.getComplete(),
                entity.getInsDate(),
                entity.getDueDate()
        );
        dto.setId(entity.getId());
        return dto;
    }
}