<%--
  Created by IntelliJ IDEA.
  User: Tim
  Date: 11/1/2025
  Time: 2:44 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Task Manager</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
</head>
<body>
<h1>Task Manager</h1>

<div class="task-card">
    <h2>Your Tasks</h2>

    <ul class="task-list">
        <%
            java.util.List tasks = (java.util.List) request.getAttribute("tasks");
            if (tasks != null && !tasks.isEmpty()) {
                for (Object o : tasks) {
                    com.butlert.todolistmanager.dto.TaskDTO t =
                            (com.butlert.todolistmanager.dto.TaskDTO) o;
        %>
        <li>
            <span>
                <strong><%= t.getTaskName() %></strong>
                <% if (t.getDueDate() != null) { %>
                    (Due: <%= t.getDueDate() %>)
                <% } %>
            </span>

            <form action="<%= request.getContextPath() %>/tasks/delete" method="post" style="margin:0;">
                <input type="hidden" name="id" value="<%= t.getId() %>">
                <input type="submit" value="Delete" class="btn btn-delete">
            </form>
        </li>
        <%
            }
        } else {
        %>
        <li>No tasks yet.</li>
        <%
            }
        %>
    </ul>

    <h3>Add a new task</h3>
    <form class="add-form" action="<%= request.getContextPath() %>/tasks/add" method="post">
        <input type="text" name="taskName" placeholder="Task name" required>
        <input type="date" name="dueDate" required>
        <!-- your converter needs categoryId so we keep it -->
        <input type="number" name="categoryId" value="1" min="1" required>
        <input type="submit" value="Add Task" class="btn">
    </form>
</div>

</body>
</html>
