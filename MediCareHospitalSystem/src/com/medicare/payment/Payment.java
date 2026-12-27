package com.medicare.payment;

public interface Payment {
    boolean processPayement(double amount);

    boolean processPayment(double amount);
    void displayPaymentDetails();
}
