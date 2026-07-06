package com.solar.servlets;

import java.io.IOException;
import java.sql.*;
import java.util.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class EnergyServlet extends HttpServlet {
    private static final String URL = "jdbc:mysql://localhost:3307/solardb";
    private static final String USER = "root";
    private static final String PASS = "2002mahi@0616";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<String> dates = new ArrayList<>();
        List<Integer> generated = new ArrayList<>();
        List<Integer> consumed = new ArrayList<>();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASS);

            String query = "SELECT date, energy_generated_kwh, energy_consumed_kwh FROM readings ORDER BY date";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                dates.add(rs.getString("date"));
                generated.add(rs.getInt("energy_generated_kwh"));
                consumed.add(rs.getInt("energy_consumed_kwh"));
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        request.setAttribute("dates", dates);
        request.setAttribute("generated", generated);
        request.setAttribute("consumed", consumed);
        RequestDispatcher rd = request.getRequestDispatcher("energy.jsp");
        rd.forward(request, response);
    }
}
