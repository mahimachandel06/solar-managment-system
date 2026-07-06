package com.solar.model;

public class BillModel {

        private int billId;
        private String month;
        private int totalGeneratedKwh;
        private int totalConsumedKwh;
        private double savingsAmount;
        private double maintenanceCharge;
        private String paymentStatus;

        // Getters and Setters
        public int getBillId() { return billId; }
        public void setBillId(int billId) { this.billId = billId; }

        public String getMonth() { return month; }
        public void setMonth(String month) { this.month = month; }

        public int getTotalGeneratedKwh() { return totalGeneratedKwh; }
        public void setTotalGeneratedKwh(int totalGeneratedKwh) { this.totalGeneratedKwh = totalGeneratedKwh; }

        public int getTotalConsumedKwh() { return totalConsumedKwh; }
        public void setTotalConsumedKwh(int totalConsumedKwh) { this.totalConsumedKwh = totalConsumedKwh; }

        public double getSavingsAmount() { return savingsAmount; }
        public void setSavingsAmount(double savingsAmount) { this.savingsAmount = savingsAmount; }

        public double getMaintenanceCharge() { return maintenanceCharge; }
        public void setMaintenanceCharge(double maintenanceCharge) { this.maintenanceCharge = maintenanceCharge; }

        public String getPaymentStatus() { return paymentStatus; }
        public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }
    }


