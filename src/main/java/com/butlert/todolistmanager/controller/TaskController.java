package com.butlert.todolistmanager.controller;

import com.butlert.todolistmanager.dto.TaskDTO;
import com.butlert.todolistmanager.repository.TaskRepositoryImpl;
import com.butlert.todolistmanager.service.TaskService;
import com.butlert.todolistmanager.utils.Validator;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

public class TaskController extends HttpServlet {
    private TaskService taskService;

    @Override
    public void init() throws ServletException {
        this.taskService = new TaskService(
                new TaskRepositoryImpl(),
                new Validator()
        );
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<TaskDTO> tasks = taskService.getAllTasks();
        request.setAttribute("tasks", tasks);
        request.getRequestDispatcher("/WEB-INF/views/task-list.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = request.getPathInfo();
        if (path == null) {
            response.sendRedirect(request.getContextPath() + "/tasks");
            return;
        }

        switch (path) {
            case "/add":
                handleAdd(request);
                break;
            case "/delete":
                handleDelete(request);
                break;
        }

        response.sendRedirect(request.getContextPath() + "/tasks");
    }

    private void handleAdd(HttpServletRequest request) {
        String name = request.getParameter("taskName");
        String due = request.getParameter("dueDate");
        String categoryIdStr = request.getParameter("categoryId");

        Integer categoryId = (categoryIdStr != null && !categoryIdStr.isBlank()) ? Integer.parseInt(categoryIdStr) : null;

        TaskDTO dto = new TaskDTO(
                categoryId,
                null,
                name,
                false,
                java.time.LocalDate.now(),
                java.time.LocalDate.parse(due)
        );
        taskService.addTask(dto);
    }

    private void handleDelete(HttpServletRequest request) {
        String idString = request.getParameter("id");
        if (idString != null) {
            int id = Integer.parseInt(idString);
            taskService.deleteTask(id);
        }
    }

}
