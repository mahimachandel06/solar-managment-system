package com.solar.servlets;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.sql.*;
import java.math.BigDecimal;

public class SolarServlet extends HttpServlet {

    public SolarServlet(){
        super();
    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Parameters from JSP
        String location = request.getParameter("location");
        String capacityKw = request.getParameter("capacity_kw");
        String installationDate = request.getParameter("installation_date");

        // user_id session se fetch karo
        HttpSession session = request.getSession();
        Integer userIdObj = (Integer) session.getAttribute("user_id");
        if (userIdObj == null) {
            response.sendRedirect("login.jsp"); // agar login nahi hua
            return;
        }
        int userId = userIdObj.intValue();


        Connection con = null;
        PreparedStatement ps = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3307/solardb", "root", "2002mahi@0616");

            ps = con.prepareStatement(
                    "INSERT INTO solar_panels(user_id, location, capacity_kw, installation_date) VALUES (?, ?, ?, ?)"
            );
            ps.setInt(1, userId);
            ps.setString(2, location);
            BigDecimal capacity = new BigDecimal(capacityKw.trim());
            ps.setBigDecimal(3, capacity);

            ps.setDate(4, java.sql.Date.valueOf(installationDate));

            int rows = ps.executeUpdate();
            if (rows > 0) {
                response.sendRedirect("solar_view.jsp"); // success → panels list page
            } else {
                response.sendRedirect("error.jsp"); // optional error page
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
        } finally {
            try { if (ps != null) ps.close(); } catch (Exception e) {}
            try { if (con != null) con.close(); } catch (Exception e) {}
        }
    }
}