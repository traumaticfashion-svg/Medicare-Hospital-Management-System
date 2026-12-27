package com.medicare.service;

import com.medicare.model.Bill;
import com.medicare.payment.Payment;
import com.medicare.enums.PaymentStatus;

import java.util.ArrayList;

public class BillingService {

    private ArrayList<Bill> bills = new ArrayList<>();

    // Add bill
    public boolean addBill(Bill bill) {

        if (bill == null) {
            System.out.println("Invalid bill details!");
            return false;
        }

        if (searchBill(bill.getBillId()) != null) {
            System.out.println("Bill ID already exists!");
            return false;
        }

        bills.add(bill);

        System.out.println("Bill added successfully!");
        return true;
    }

    // View all bills
    public void viewBills() {

        if (bills.isEmpty()) {
            System.out.println("No bills found!");
            return;
        }

        for (Bill b : bills) {
            System.out.println(b);
        }
    }

    // Search bill
    public Bill searchBill(int id) {

        for (Bill b : bills) {
            if (b.getBillId() == id) {
                return b;
            }
        }

        return null;
    }

    // Delete bill
    public boolean deleteBill(int id) {

        Bill bill = searchBill(id);

        if (bill != null) {
            bills.remove(bill);
            System.out.println("Bill deleted successfully!");
            return true;
        }

        System.out.println("Bill not found!");
        return false;
    }

    // Process bill payment
    public boolean payBill(int id, Payment payment) {

        Bill bill = searchBill(id);

        if (bill == null) {
            System.out.println("Bill not found!");
            return false;
        }

        if (payment == null) {
            System.out.println("Invalid payment method!");
            return false;
        }

        if (bill.getPaymentStatus() == PaymentStatus.PAID) {
            System.out.println("This bill is already paid!");
            return false;
        }

        bill.setPaymentStatus(PaymentStatus.PAID);

        System.out.println("Payment successful for Bill ID: " + id);

        return true;
    }

    // Get bills for reports
    public ArrayList<Bill> getBills() {
        return bills;
    }

    // Calculate total revenue from paid bills
    public double getTotalRevenue() {

        double totalRevenue = 0;

        for (Bill bill : bills) {

            if (bill.getPaymentStatus() == PaymentStatus.PAID) {
                totalRevenue += bill.getFinalAmount();
            }
        }

        return totalRevenue;
    }
}