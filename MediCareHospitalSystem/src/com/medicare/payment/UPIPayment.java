package com.medicare.payment;
public class UPIPayment implements Payment {
    private double amount;
    private final String upiId;
    public UPIPayment(String upiId) { this.upiId = upiId == null ? "" : upiId; }

    @Override
    public boolean processPayement(double amount) {
        return false;
    }

    @Override public boolean processPayment(double amount) {
        if (amount <= 0 || !upiId.contains("@")) return false;
        this.amount = amount;
        System.out.println("UPI payment successful (demo only; no real transaction is made).");
        return true;
    }
    @Override public void displayPaymentDetails() {
        System.out.printf("Payment mode: UPI | UPI ID: %s | Amount: Rs. %.2f%n", upiId, amount);
    }
}