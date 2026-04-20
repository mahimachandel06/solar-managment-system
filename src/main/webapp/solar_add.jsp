
  Created by IntelliJ IDEA.
  User: chand
  Date: 11-04-2026
  Time: 23:21
  To change this template use File | Settings | File Templates.
--%<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>Add Solar Panel</title>
    <link rel="stylesheet" type="text/css" href="css/solar.css"> <!-- same CSS as login/register -->
</head>
<body>
    <div class="navbar">
        <a href="index.jsp">Home</a>
        <a href="login.jsp">Login</a>
        <a href="register.jsp">Register</a>
        <a href="userdashboard.jsp">Dashboard</a>
    </div>

    <div class="form-container">
        <h2>Add Solar Panel</h2>
        <form action="SolarServlet" method="post">
            <!-- user_id session se servlet mein handle hoga -->
            <input type="text" name="location" placeholder="Location" required>
            <input type="number" step="0.01" name="capacity_kw" placeholder="Capacity (kW)" required>
            <input type="date" name="installation_date" required>
            <button type="submit">Submit</button>
        </form>
    </div>
</body>
</html>

