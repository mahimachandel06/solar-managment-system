<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>
    <link rel="stylesheet" type="text/css" href="css/admin.css">
</head>
<body>
    <h2>Welcome, Admin</h2>

    <div class="admin-container">
        <div class="admin-card">
            <h3>Manage Users</h3>
            <a href="manageUsers.jsp">Go to Manage Users</a>
        </div>

        <div class="admin-card">
            <h3>View Reports</h3>
            <a href="viewReport.jsp">Go to View Reports</a>
        </div>

        <div class="admin-card">
            <h3>System Settings</h3>
            <a href="systemSettings.jsp">Go to Settings</a>
        </div>

        <div class="admin-card">
            <h3>Admin Logs</h3>
            <a href="adminLogs.jsp">View Admin Logs</a>
        </div>
    </div>

    <!-- Logout Button -->
    <div class="logout">
        <a href="LogoutServlet">Logout</a>
    </div>
</body>
</html>
