package com.medicare.payment;
public class CardPayment implements Payment {
    private double amount;
    private final String cardNumber;
    public CardPayment(String cardNumber) { this.cardNumber = cardNumber == null ? "" : cardNumber; }

    @Override
    public boolean processPayement(double amount) {
        return false;
    }

    @Override public boolean processPayment(double amount) {
        if (amount <= 0 || cardNumber.length() < 4) return false;
        this.amount = amount;
        System.out.println("Card payment successful (demo only; no real transaction is made).");
        return true;
    }
    @Override public void displayPaymentDetails() {
        String lastFour = cardNumber.length() >= 4 ? cardNumber.substring(cardNumber.length()-4) : "----";
        System.out.printf("Payment mode: Card | Card ending: %s | Amount: Rs. %.2f%n", lastFour, amount);
    }
}