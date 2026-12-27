package com.medicare.model;

import com.medicare.enums.PaymentStatus;

public class Bill {

    private int billId;
    private Appointment appointment;
    private double amount;
    private double discount;
    private double finalAmount;
    private PaymentStatus paymentStatus;

    // Constructor
    public Bill(int billId, Appointment appointment,
                double amount, double discount,
                double finalAmount, PaymentStatus paymentStatus) {

        this.billId = billId;
        this.appointment = appointment;
        this.amount = amount;
        this.discount = discount;
        this.finalAmount = finalAmount;
        this.paymentStatus = paymentStatus;
    }

    public int getBillId() {
        return billId;
    }

    public Appointment getAppointment() {
        return appointment;
    }

    public double getAmount() {
        return amount;
    }

    public double getDiscount() {
        return discount;
    }

    public double getFinalAmount() {
        return finalAmount;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    @Override
    public String toString() {

        return "\n===== BILL DETAILS =====" +
                "\nBill ID: " + billId +
                "\nAppointment ID: " + appointment.getAppointmentId() +
                "\nOriginal Amount: Rs. " + amount +
                "\nDiscount: Rs. " + discount +
                "\nFinal Amount: Rs. " + finalAmount +
                "\nPayment Status: " + paymentStatus;
    }
}