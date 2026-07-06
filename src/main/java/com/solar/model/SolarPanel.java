package com.solar.model;
import java.math.BigDecimal;
import java.sql.Date;

public class SolarPanel {
    private int panelId;
    private String location;
    private BigDecimal capacityKw;
    private Date installationDate;

    public int getPanelId() { return panelId; }
    public void setPanelId(int panelId) { this.panelId = panelId; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public BigDecimal getCapacityKw() { return capacityKw; }
    public void setCapacityKw(BigDecimal capacityKw) { this.capacityKw = capacityKw; }

    public Date getInstallationDate() { return installationDate; }
    public void setInstallationDate(Date installationDate) { this.installationDate = installationDate; }
}
