// Fetch dynamic chart data
fetch("ChartDataServlet")
    .then(response => response.json())
    .then(json => {
        // Monthly Registrations Chart
        new Chart(document.getElementById('registrationChart'), {
            type: 'bar',
            data: {
                labels: json.labels,
                datasets: [{
                    label: 'Registrations',
                    data: json.registrations,
                    backgroundColor: '#007BFF'
                }]
            }
        });

        // Revenue Growth Chart
        new Chart(document.getElementById('revenueChart'), {
            type: 'line',
            data: {
                labels: json.labels,
                datasets: [{
                    label: 'Revenue (₹)',
                    data: json.revenue,
                    borderColor: '#28a745',
                    backgroundColor: 'rgba(40,167,69,0.2)',
                    fill: true,
                    tension: 0.3
                }]
            }
        });
    })
    .catch(err => console.error("Error loading chart data:", err));