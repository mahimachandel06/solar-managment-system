<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard - System Settings</title>
    <link rel="stylesheet" href="css/systemSettings.css">
</head>
<body>
    <div class="sidebar">
        <h2>Admin Dashboard</h2>
        <ul>
            <li><a href="adminDashboard.jsp">Dashboard</a></li>
            <li><a href="manageUsers.jsp">Manage Users</a></li>
            <li><a href="userBills.jsp">Manage Bills</a></li>
            <li><a href="viewReport.jsp">View Reports</a></li>
            <li class="active"><a href="systemSettings.jsp">System Settings</a></li>
            <li><a href="LogoutServlet">Logout</a></li>
        </ul>
    </div>

    <div class="main-content">
        <h2>System Settings</h2>
        <form action="SystemSettingsServlet" method="post">
            <label>Application Name:</label>
            <input type="text" name="appName" value="Solar Management System">

            <label>Theme Color:</label>
            <select name="themeColor">
                <option value="blue">Blue</option>
                <option value="green">Green</option>
                <option value="red">Red</option>
            </select>

            <label>Dark Mode:</label>
            <select name="darkMode">
                <option value="true">Enabled</option>
                <option value="false">Disabled</option>
            </select>

            <label>Password Policy:</label>
            <input type="text" name="passwordPolicy" value="Minimum 8 Characters">

            <label>Notifications:</label>
            <select name="notifications">
                <option value="true">Enabled</option>
                <option value="false">Disabled</option>
            </select>

            <button type="submit">Save Settings</button>
        </form>
    </div>
</body>
</html>
