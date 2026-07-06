// Example data
const labels = ["Mon", "Tue", "Wed", "Thu", "Fri","sat","sun"];
const dailyOutput = [100, 120, 140, 160, 180,230,90];

const canvas = document.getElementById("energyChart");
const ctx = canvas.getContext("2d");

// Axis
ctx.beginPath();
ctx.moveTo(40, 20);
ctx.lineTo(40, 260);
ctx.lineTo(580, 260);
ctx.strokeStyle = "#888";
ctx.stroke();

// Plot points
const stepX = (canvas.width - 80) / (labels.length - 1);
const maxY = Math.max(...dailyOutput);

ctx.beginPath();
dailyOutput.forEach((val, i) => {
    const x = 40 + i * stepX;
    const y = 260 - (val / maxY) * 220;

    if (i === 0) ctx.moveTo(x, y);
    else ctx.lineTo(x, y);

    // Point
    ctx.fillStyle = "#006400";
    ctx.beginPath();
    ctx.arc(x, y, 5, 0, Math.PI * 2);
    ctx.fill();

    // Label
    ctx.fillStyle = "#333";
    ctx.fillText(labels[i], x - 10, 280);
});
ctx.strokeStyle = "#006400";
ctx.lineWidth = 2;
ctx.stroke();
