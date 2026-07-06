package com.solar.servlets;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.sql.*;
import java.util.*;




public class SystemSettingsServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String appName = request.getParameter("appName");
        String themeColor = request.getParameter("themeColor");
        String darkMode = request.getParameter("darkMode");
        String passwordPolicy = request.getParameter("passwordPolicy");
        String notifications = request.getParameter("notifications");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3307/solar_db", "root", "2002mahi@0616");

            PreparedStatement ps = con.prepareStatement(
                    "UPDATE system_settings SET app_name=?, theme_color=?, dark_mode=?, password_policy=?, notifications_enabled=? WHERE id=1");

            ps.setString(1, appName);
            ps.setString(2, themeColor);
            ps.setString(3, darkMode);
            ps.setString(4, passwordPolicy);
            ps.setString(5, notifications);
            ps.executeUpdate();

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        response.sendRedirect("systemSettings.jsp");
    }
}

