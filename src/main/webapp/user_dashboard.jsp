<%--
  Created by IntelliJ IDEA.
  User: chand
  Date: 09-04-2026
  Time: 00:04
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>User Dashboard</title>
    <link rel="stylesheet" type="text/css" href="./css/dashboard.css">
</head>
<body>
<div class="dashboard">
    <div class="card">
        <h3>Add Solar Panel</h3>
        <a href="solar_add.jsp" class="btn">click here</a>
    </div>
    <div class="card">
        <h3>View Solar Panels</h3>
        <a href="SolarViewServlet" class="btn">click here</a>
    </div>
    <div class="card">
        <h3>Energy Monitoring</h3>
        <a href="energy.jsp" class="btn">click here</a>
    </div>

     <div class="card">
            <h3>My Bills</h3>
            <a href="userBills.jsp" class="btn">click here</a>
        </div>
    <div class="card">
        <h3>Logout</h3>
        <!-- Logout button -->
        <button class="btn1" onclick="showLogoutPrompt()">Logout</button>

        <!-- Modal -->
        <div id="logoutModal" class="modal">
          <div class="modal-content">
            <h3>Do you want to logout?</h3>
            <button class="confirm" onclick="confirmLogout()">Confirm</button>
            <button class="cancel" onclick="cancelLogout()">Cancel</button>
          </div>
        </div>

    </div>
</div>
</body>
  <script>
    function showLogoutPrompt() {
      document.getElementById("logoutModal").style.display = "block";
    }

    function confirmLogout() {
      window.location.href = "LogoutServlet"; // backend servlet call
    }

    function cancelLogout() {
      document.getElementById("logoutModal").style.display = "none";
    }
  </script>


</html>

