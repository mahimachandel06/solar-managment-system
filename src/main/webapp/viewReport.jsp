<!DOCTYPE html>
<html>
<head>
    <title>View Reports</title>
    <link rel="stylesheet" type="text/css" href="css/reports.css">
    <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
</head>
<body>
    <h2>View Reports</h2>

    <!-- Summary Boxes -->
    <div class="summary-container">
        <div class="summary-box">
            <h3>Total Users:</h3>
            <p id="totalUsers">Loading...</p>
        </div>
        <div class="summary-box">
            <h3>Active Sessions:</h3>
            <p id="activeSessions">Loading...</p>
        </div>
    </div>

    <!-- Charts -->
    <div class="charts-container">
        <div class="chart">
            <h3>Monthly Registrations</h3>
            <canvas id="registrationChart"></canvas>
        </div>
        <div class="chart">
            <h3>Revenue Growth</h3>
            <canvas id="revenueChart"></canvas>
        </div>
    </div>

    <a href="AdminServlet" class="back-link">Back to Dashboard</a>

    <script src="js/chartData.js"></script>
</body>
</html>
