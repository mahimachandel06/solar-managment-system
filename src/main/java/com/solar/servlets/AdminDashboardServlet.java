package com.solar.servlets;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.sql.*;
import java.util.ArrayList;

public class AdminDashboardServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("role") == null ||
                !session.getAttribute("role").equals("admin")) {
            response.sendRedirect("login.jsp");
            return;
        }

        
        ArrayList<String> userList = new ArrayList<>();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3307/solar_db", "root", "2002mahi@0616");

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT username FROM users");

            while (rs.next()) {
                userList.add(rs.getString("username"));
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        
        request.setAttribute("users", userList);

        
        request.getRequestDispatcher("adminDashboard.jsp").forward(request, response);
    }
}
