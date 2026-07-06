package com.solar.servlets;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.sql.*;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;


public class ChartDataServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        JsonArray months = new JsonArray();
        JsonArray registrations = new JsonArray();
        JsonArray revenue = new JsonArray();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3307/solar_db", "root", "2002mahi@0616");

            Statement st = con.createStatement();

        
            ResultSet rs = st.executeQuery(
                    "SELECT r.month, r.count, rv.revenue " +
                            "FROM registrations r " +
                            "JOIN revenue_data rv ON r.month = rv.month " +
                            "ORDER BY r.month"
            );

            while (rs.next()) {
                months.add(rs.getString("month"));       
                registrations.add(rs.getInt("count"));   
                revenue.add(rs.getInt("revenue"));       
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        JsonObject json = new JsonObject();
        json.add("labels", months);
        json.add("registrations", registrations);
        json.add("revenue", revenue);

        response.setContentType("application/json");
        response.getWriter().write(json.toString());
    }
}

