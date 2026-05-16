package main.services;

import main.interfaces.Payable;

public class PaymentService implements Payable {
    private double totalRevenue;

    public PaymentService() {
        this.totalRevenue = 0.0;
    }

    @Override
    public double calculateFinalAmount(double baseFee) {
        return baseFee; // No tax applied
    }

    public void processPayment(double amount) {
        this.totalRevenue += amount;
    }

    public double getTotalRevenue() {
        return totalRevenue;
    }
    
    public void setTotalRevenue(double revenue) {
        this.totalRevenue = revenue;
    }
}
