
package com.solar.servlets;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.sql.*;

public class ViewReportServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int totalUsers = 0;
        int activeSessions = 0;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3307/solar_db", "root", "2002mahi@1606");

            Statement st = con.createStatement();

            
            ResultSet rs1 = st.executeQuery("SELECT COUNT(*) FROM users");
            if (rs1.next()) totalUsers = rs1.getInt(1);

            
            ResultSet rs2 = st.executeQuery("SELECT COUNT(*) FROM sessions WHERE status='active'");
            if (rs2.next()) activeSessions = rs2.getInt(1);

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        
        response.setContentType("application/json");
        response.getWriter().write("{\"totalUsers\":" + totalUsers + ",\"activeSessions\":" + activeSessions + "}");
    }
}
