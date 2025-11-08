<%--
  Created by IntelliJ IDEA.
  User: Tim
  Date: 11/2/2025
  Time: 7:54 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Add Task</title>
</head>
<body>
<h1>Add Task</h1>

<form action="<%= request.getContextPath() %>/tasks" method="post">
    <label>Task Name:</label>
    <input type="text" name="taskName" required />

    <br><br>

    <label>Due Date (YYYY-MM-DD):</label>
    <input type="date" name="dueDate" required />

    <br><br>

    <label>Category ID:</label>
    <input type="number" name="categoryId" value="1" required />
    <!-- for now we hardcode / type the ID; later we can make a dropdown -->

    <br><br>

    <button type="submit">Save</button>
</form>

<p><a href="<%= request.getContextPath() %>/tasks">Back to list</a></p>
</body>
</html>

