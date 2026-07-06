<%@ page import="java.util.*, com.solar.model.UserModel" %>
<!DOCTYPE html>
<html>
<head>
    <title>Manage Users</title>
    <link rel="stylesheet" type="text/css" href="css/manageUsers.css">
</head>
<body>
    <h2>Manage Users</h2>

    <table>
        <tr>
            <th>Username</th>
            <th>Email</th>
            <th>Role</th>
            <th>Action</th>
        </tr>

        <%
            List<UserModel> users = (List<UserModel>) request.getAttribute("users");
            if (users != null && !users.isEmpty()) {
                for (UserModel user : users) {
        %>
        <tr>
            <td><%= user.getUsername() %></td>
            <td><%= user.getEmail() %></td>
            <td><%= user.getRole() %></td>
            <td><a href="deleteUser?id=<%= user.getId() %>">Delete</a></td>
        </tr>
        <%
                }
            } else{
        %>
        <tr><td colspan="4">No users found.</td></tr>
    </table>
    <%
    }
    %>

    <!-- Back to Dashboard -->
    <a href="AdminDashboardServlet" class="back-link">Back to Dashboard</a>
</body>
</html>

