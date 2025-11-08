package com.butlert.todolistmanager.dto;

import java.time.LocalDate;

public class TaskDTO {

    private Integer id;
    private Integer categoryId;
    private String categoryName;   // <- optional convenience field
    private String taskName;
    private Boolean complete = false;
    private LocalDate insDate;
    private LocalDate dueDate;

    public TaskDTO() {

    }

    public TaskDTO(Integer categoryId,
                   String categoryName,
                   String taskName,
                   Boolean complete,
                   LocalDate insDate,
                   LocalDate dueDate) {
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.taskName = taskName;
        this.complete = complete;
        this.insDate = insDate;
        this.dueDate = dueDate;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public Integer getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Integer categoryId) {
        this.categoryId = categoryId;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public Boolean getComplete() {
        return complete;
    }

    public void setComplete(Boolean complete) {
        this.complete = complete;
    }

    public LocalDate getInsDate() {
        return insDate;
    }

    public void setInsDate(LocalDate insDate) {
        this.insDate = insDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    @Override
    public String toString() {
        return "TaskDTO{" +
                "id=" + id +
                ", categoryId=" + categoryId +
                ", categoryName='" + categoryName + '\'' +
                ", taskName='" + taskName + '\'' +
                ", complete=" + complete +
                ", insDate=" + insDate +
                ", dueDate=" + dueDate +
                '}';
    }
}
