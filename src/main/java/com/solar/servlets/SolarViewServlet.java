package com.solar.servlets;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.sql.*;
import java.util.*;
import com.solar.model.SolarPanel;


    public class SolarViewServlet extends HttpServlet {

        protected void doGet(HttpServletRequest request, HttpServletResponse response)
                throws ServletException, IOException {

            HttpSession session = request.getSession();
            Integer userId = (Integer) session.getAttribute("user_id");

            if (userId == null) {
                response.sendRedirect("login.jsp");
                return;
            }

            List<SolarPanel> panels = new ArrayList<>();

            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3307/solardb", "root", "2002mahi@0616");

                PreparedStatement ps = con.prepareStatement(
                        "SELECT * FROM solar_panels WHERE user_id=?");
                ps.setInt(1, userId);
                ResultSet rs = ps.executeQuery();

                while (rs.next()) {
                    SolarPanel sp = new SolarPanel();
                    sp.setPanelId(rs.getInt("panel_id"));
                    sp.setLocation(rs.getString("location"));
                    sp.setCapacityKw(rs.getBigDecimal("capacity_kw"));
                    sp.setInstallationDate(rs.getDate("installation_date"));
                    panels.add(sp);
                }

                rs.close();
                ps.close();
                con.close();

            } catch (Exception e) {
                e.printStackTrace();
            }

            request.setAttribute("panels", panels);
            RequestDispatcher rd = request.getRequestDispatcher("solar_view.jsp");
            rd.forward(request, response);
        }
    }


