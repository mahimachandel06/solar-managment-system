package com.solar.servlets;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.sql.*;
import java.util.*;
import com.solar.model.UserModel;

public class ManageUsersServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<UserModel> userList = new ArrayList<>();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3307/solar_db", "root", "2002mahi@0616");

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT id, username, email, role FROM users");

            while (rs.next()) {
                UserModel u = new UserModel(rs.getInt("id"), rs.getString("username"),
                        rs.getString("email"), rs.getString("role"));
                userList.add(u);
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        request.setAttribute("users", userList);
        request.getRequestDispatcher("manageUsers.jsp").forward(request, response);
    }
}
