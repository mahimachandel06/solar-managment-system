package com.solar.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.solar.model.BillModel;
import com.solar.model.DBConnection;

@WebServlet("/BillServlet")
public class BillServlet extends HttpServlet{

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<BillModel> billList = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();
            
            int userId = (Integer) request.getSession().getAttribute("userId");

            PreparedStatement ps = con.prepareStatement(
                    "SELECT bill_id, month, total_generated_kwh, total_consumed_kwh, savings_amount, maintenance_charge, payment_status FROM bills WHERE user_id=?"
            );
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while(rs.next()) {
                BillModel b = new BillModel();
                b.setBillId(rs.getInt("bill_id"));
                b.setMonth(rs.getString("month"));
                b.setTotalGeneratedKwh(rs.getInt("total_generated_kwh"));
                b.setTotalConsumedKwh(rs.getInt("total_consumed_kwh"));
                b.setSavingsAmount(rs.getDouble("savings_amount"));
                b.setMaintenanceCharge(rs.getDouble("maintenance_charge"));
                b.setPaymentStatus(rs.getString("payment_status"));
                billList.add(b);
            }

            request.setAttribute("bills", billList);
            request.getRequestDispatcher("userBills.jsp").forward(request, response);

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}

