package com.medicare.payment;
public class CashPayment implements Payment {
    private double amount;

    @Override
    public boolean processPayement(double amount) {
        return false;
    }

    @Override public boolean processPayment(double amount) {
        if (amount <= 0) return false;
        this.amount = amount;
        System.out.println("Cash payment successful.");
        return true;
    }
    @Override public void displayPaymentDetails() {
        System.out.printf("Payment mode: Cash | Amount: Rs. %.2f%n", amount);
    }
}