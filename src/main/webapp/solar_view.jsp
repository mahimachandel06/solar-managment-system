
<%@ page import="java.util.*" %>
<%@ page import="com.solar.model.SolarPanel" %>

<!DOCTYPE html>
<html>
<head>
    <title>View Solar Panels</title>
    <style>
        table { border-collapse: collapse; width: 80%; margin: auto; }
        th, td { border: 1px solid #ccc; padding: 8px; text-align: center; }
        th { background-color: #f2f2f2; }
    </style>
</head>
<body>
<h2 style="text-align:center;">Your Solar Panels</h2>
<table>
    <tr>
        <th>Panel ID</th>
        <th>Location</th>
        <th>Capacity (kW)</th>
        <th>Installation Date</th>
    </tr>
    <%
        List<SolarPanel> panels = (List<SolarPanel>) request.getAttribute("panels");
        if (panels != null && !panels.isEmpty()) {
            for (SolarPanel sp : panels) {
    %>
    <tr>
        <td><%= sp.getPanelId() %></td>
        <td><%= sp.getLocation() %></td>
        <td><%= sp.getCapacityKw() %></td>
        <td><%= sp.getInstallationDate() %></td>
    </tr>
    <%
        }
    } else {
    %>
    <tr><td colspan="4">No panels found.</td></tr>
    <%
        }
    %>
</table>
</body>
</html>
