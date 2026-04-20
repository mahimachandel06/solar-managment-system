<%--
  Created by IntelliJ IDEA.
  User: chand
  Date: 11-04-2026
  Time: 12:41
  To change this template use File | Settings | File Templates.
--%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Register - Solar Management System</title>
    <link rel="stylesheet" type="text/css" href= "css/style.css?v=2">
</head>
<body class="register-page">
<div class="navbar">
    <a href="index.jsp">Home</a>
    <a href="login.jsp">Login</a>
    <a href="register.jsp">Register</a>
</div>

<div class="register-container">
    <h2>Register</h2>
    <form action="RegisterServlet" method="post">
        <input type="text" name="username" placeholder="Username" required>
        <input type="password" name="password" placeholder="Password" required>
        <input type="email" name="email" placeholder="Email Address" required>

        <select name="role" required>
            <option value="">Select Role</option>
            <option value="user">User</option>
            <option value="admin">Admin</option>
        </select>
        <button type="submit">Register</button>
    </form>
</div>
</body>
</html>
