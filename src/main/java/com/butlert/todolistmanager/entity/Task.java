package com.butlert.todolistmanager.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity @Table(name = "tasks")
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CATEGORY_ID", nullable = false)
    private TaskCategory taskCategory;

    @Column(name = "CATEGORY_ID", insertable = false, updatable = false)
    private Integer categoryId;

    @Column(name = "TASK_NAME", nullable = false, length = 100)
    private String taskName;

    @Column(name = "COMPLETE", nullable = false)
    private Boolean complete = false;

    @Column(name = "INS_DATE", nullable = false)
    private LocalDate insDate;

    @Column(name = "DUE_DATE")
    private LocalDate dueDate;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public TaskCategory getTaskCategory() {
        return taskCategory;
    }

    public void setTaskCategory(TaskCategory taskCategory) {
        this.taskCategory = taskCategory;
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
        Integer catId = this.getCategoryId();
        return "Task{" +
                "id=" + id +
                ", categoryId=" + catId +
                ", taskName='" + taskName + '\'' +
                ", complete=" + complete +
                ", insDate=" + insDate +
                ", dueDate=" + dueDate +
                '}';
    }
}