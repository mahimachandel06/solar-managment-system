package com.solar.servlets;



import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class RegisterServlet extends HttpServlet {
    public RegisterServlet() {
        super(); // default constructor
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String role = request.getParameter("role");
        String email = request.getParameter("email");


        try {
            // JDBC connection
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3307/solardb", "root", "2002mahi@0616");

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO users (username, password, role , email) VALUES (?, ?, ?,?)");
            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, role);
            ps.setString(4,email);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                out.println("<h2>Registration Successful! User added.</h2>");
            } else {
                out.println("<h2>Registration Failed. Try again.</h2>");
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace(out);
        }
    }
}

