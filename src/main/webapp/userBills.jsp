<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List, model.BillModel" %>
<html>
<head>
  <title>My Bills</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <style>
    body {
      background: url('images/solar-bg.jpg') no-repeat center center fixed;
      background-size: cover;
    }
    .bill-container {
      background-color: rgba(255,255,255,0.9);
      border-radius: 10px;
      padding: 20px;
      margin-top: 50px;
      box-shadow: 0 0 15px rgba(0,0,0,0.2);
    }
    .table th {
      background-color: #0d6efd;
      color: white;
    }
    .btn-pay {
      background-color: #28a745;
      color: white;
      font-weight: 600;
    }
    .btn-pay:hover {
      background-color: #218838;
    }
  </style>
</head>
<body>
  <div class="container bill-container">
    <h3 class="text-center mb-4 text-primary">My Bills</h3>
    <table class="table table-bordered text-center">
      <thead>
        <tr>
          <th>Month</th>
          <th>Generated (kWh)</th>
          <th>Consumed (kWh)</th>
          <th>Savings (₹)</th>
          <th>Maintenance (₹)</th>
          <th>Status</th>
          <th>Action</th>
        </tr>
      </thead>
      <tbody>
        <%
          List<BillModel> bills = (List<BillModel>) request.getAttribute("bills");
          double totalDue = 0;
          if(bills != null && !bills.isEmpty()) {
            for(BillModel b : bills) {
              if("Pending".equals(b.getPaymentStatus())) totalDue += b.getMaintenanceCharge();
        %>
        <tr>
          <td><%= b.getMonth() %></td>
          <td><%= b.getTotalGeneratedKwh() %></td>
          <td><%= b.getTotalConsumedKwh() %></td>
          <td>₹<%= b.getSavingsAmount() %></td>
          <td>₹<%= b.getMaintenanceCharge() %></td>
          <td>
            <% if("Pending".equals(b.getPaymentStatus())) { %>
              <span class="badge bg-warning text-dark">Pending</span>
            <% } else { %>
              <span class="badge bg-success">Paid</span>
            <% } %>
          </td>
          <td>
            <% if("Pending".equals(b.getPaymentStatus())) { %>
              <form action="PaymentServlet" method="post">
                <input type="hidden" name="billId" value="<%= b.getBillId() %>">
                <input type="hidden" name="amount" value="<%= b.getMaintenanceCharge() %>">
                <button type="submit" class="btn btn-pay btn-sm">Pay Now</button>
              </form>
            <% } else { %>
              <span class="badge bg-success">Paid</span>
            <% } %>
          </td>
        </tr>
        <%
            }
          } else {
        %>
        <tr><td colspan="7">No bills found</td></tr>
        <% } %>
      </tbody>
    </table>

    <h5 class="text-center mt-3">Total Due: ₹<%= totalDue %></h5>
    <% if(totalDue > 0) { %>
      <div class="text-center mt-3">
        <form action="PaymentServlet" method="post">
          <input type="hidden" name="amount" value="<%= totalDue %>">
          <button type="submit" class="btn btn-primary btn-lg">Make Payment</button>
        </form>
      </div>
    <% } %>
  </div>
</body>
</html>
