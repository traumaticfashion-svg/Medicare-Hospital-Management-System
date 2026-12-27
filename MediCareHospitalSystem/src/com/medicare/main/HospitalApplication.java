package com.medicare.main;

import com.medicare.model.*;
import com.medicare.enums.*;
import com.medicare.service.*;
import com.medicare.payment.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class HospitalApplication {

    private static final Scanner sc = new Scanner(System.in);

    private static final PatientService patientService =
            new PatientService();

    private static final DoctorService doctorService =
            new DoctorService();

    private static final AppointmentService appointmentService =
            new AppointmentService();

    private static final BillingService billingService =
            new BillingService();

    private static final ReportService reportService =
            new ReportService(
                    patientService,
                    doctorService,
                    appointmentService,
                    billingService
            );

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== MEDICARE HOSPITAL MANAGEMENT SYSTEM =====");
            System.out.println("1. Patient Management");
            System.out.println("2. Doctor Management");
            System.out.println("3. Appointment Management");
            System.out.println("4. Billing Management");
            System.out.println("5. Hospital Reports");
            System.out.println("6. Search Management");
            System.out.println("7. Exit");

            choice = readInt("Enter choice: ");

            switch (choice) {

                case 1:
                    patientMenu();
                    break;

                case 2:
                    doctorMenu();
                    break;

                case 3:
                    appointmentMenu();
                    break;

                case 4:
                    billingMenu();
                    break;

                case 5:
                    reportService.generateAllReports();
                    break;

                case 6:
                    searchMenu();
                    break;

                case 7:
                    System.out.println(
                            "Thank you for using Medicare."
                    );
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 7);

        sc.close();
    }

    // ================= PATIENT MANAGEMENT =================

    private static void patientMenu() {

        int choice;

        do {
            System.out.println("\n--- PATIENT MANAGEMENT ---");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Delete Patient");
            System.out.println("5. Back");

            choice = readInt("Enter choice: ");

            switch (choice) {

                case 1:
                    addPatient();
                    break;

                case 2:
                    patientService.viewPatients();
                    break;

                case 3:
                    searchPatient();
                    break;

                case 4:
                    deletePatient();
                    break;

                case 5:
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);
    }

    private static void addPatient() {

        try {
            int id = readPositiveInt("Patient ID: ");
            String name = readText("Name: ");
            int age = readPositiveInt("Age: ");
            String gender = readText("Gender: ");
            String phone = readText("Phone: ");
            String disease = readText("Disease: ");
            String address = readText("Address: ");
            String bloodGroup = readText("Blood Group: ");

            Patient patient = new Patient(
                    id, name, age, gender, phone,
                    disease, address, bloodGroup
            );

            if (patientService.addPatient(patient)) {
                System.out.println("Patient added successfully.");
            } else {
                System.out.println("Patient ID already exists.");
            }

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void searchPatient() {

        int id = readInt("Enter Patient ID: ");

        Patient patient = patientService.searchPatient(id);

        if (patient != null) {
            patient.displayDetails();
        } else {
            System.out.println("Patient not found.");
        }
    }

    private static void deletePatient() {

        int id = readInt("Enter Patient ID: ");

        if (patientService.deletePatient(id)) {
            System.out.println("Patient deleted successfully.");
        } else {
            System.out.println("Patient not found.");
        }
    }

    // ================= DOCTOR MANAGEMENT =================

    private static void doctorMenu() {

        int choice;

        do {
            System.out.println("\n--- DOCTOR MANAGEMENT ---");
            System.out.println("1. Add Doctor");
            System.out.println("2. View Doctors");
            System.out.println("3. Search Doctor");
            System.out.println("4. Update Doctor");
            System.out.println("5. Delete Doctor");
            System.out.println("6. Back");

            choice = readInt("Enter choice: ");

            switch (choice) {

                case 1:
                    addDoctor();
                    break;

                case 2:
                    doctorService.viewDoctors();
                    break;

                case 3:
                    searchDoctor();
                    break;

                case 4:
                    updateDoctor();
                    break;

                case 5:
                    deleteDoctor();
                    break;

                case 6:
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 6);
    }

    private static void addDoctor() {

        try {
            int id = readPositiveInt("Doctor ID: ");
            String name = readText("Name: ");
            int age = readPositiveInt("Age: ");
            String gender = readText("Gender: ");
            String phone = readText("Phone: ");
            String specialization = readText("Specialization: ");
            int experience = readInt("Experience: ");

            if (experience < 0) {
                System.out.println(
                        "Experience cannot be negative."
                );
                return;
            }

            boolean available =
                    readBoolean("Available (true/false): ");

            Doctor doctor = new Doctor(
                    id, name, age, gender, phone,
                    specialization, experience, available
            );

            if (doctorService.addDoctor(doctor)) {
                System.out.println("Doctor added successfully.");
            } else {
                System.out.println("Doctor ID already exists.");
            }

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void searchDoctor() {

        int id = readInt("Enter Doctor ID: ");

        Doctor doctor = doctorService.searchDoctor(id);

        if (doctor != null) {
            doctor.displayDoctorDetails();
        } else {
            System.out.println("Doctor not found.");
        }
    }

    private static void updateDoctor() {

        int id = readInt("Doctor ID: ");

        String specialization =
                readText("New Specialization: ");

        int experience = readInt("New Experience: ");

        if (experience < 0) {
            System.out.println(
                    "Experience cannot be negative."
            );
            return;
        }

        boolean available =
                readBoolean("Available (true/false): ");

        if (doctorService.updateDoctor(
                id, specialization, experience, available)) {

            System.out.println("Doctor updated successfully.");

        } else {
            System.out.println("Doctor not found.");
        }
    }

    private static void deleteDoctor() {

        int id = readInt("Enter Doctor ID: ");

        if (doctorService.deleteDoctor(id)) {
            System.out.println("Doctor deleted successfully.");
        } else {
            System.out.println("Doctor not found.");
        }
    }

    // ================= APPOINTMENT MANAGEMENT =================

    private static void appointmentMenu() {

        int choice;

        do {
            System.out.println("\n--- APPOINTMENT MANAGEMENT ---");
            System.out.println("1. Book Appointment");
            System.out.println("2. View Appointments");
            System.out.println("3. Search Appointment");
            System.out.println("4. Cancel Appointment");
            System.out.println("5. Back");

            choice = readInt("Enter choice: ");

            switch (choice) {

                case 1:
                    bookAppointment();
                    break;

                case 2:
                    appointmentService.viewAppointments();
                    break;

                case 3:
                    searchAppointment();
                    break;

                case 4:
                    cancelAppointment();
                    break;

                case 5:
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);
    }

    private static void bookAppointment() {

        try {
            int id = readPositiveInt("Appointment ID: ");
            int patientId = readPositiveInt("Patient ID: ");
            int doctorId = readPositiveInt("Doctor ID: ");

            Patient patient =
                    patientService.searchPatient(patientId);

            Doctor doctor =
                    doctorService.searchDoctor(doctorId);

            if (patient == null || doctor == null) {
                System.out.println(
                        "Patient or Doctor not found."
                );
                return;
            }

            LocalDate date = LocalDate.parse(
                    readText("Date (YYYY-MM-DD): ")
            );

            LocalTime time = LocalTime.parse(
                    readText("Time (HH:MM): ")
            );

            String reason = readText("Reason: ");

            Appointment appointment = new Appointment(
                    id,
                    patient,
                    doctor,
                    date,
                    time,
                    AppointmentStatus.SCHEDULED,
                    reason
            );

            appointmentService.addAppointment(appointment);

            System.out.println(
                    "Appointment added successfully."
            );

        } catch (DateTimeParseException e) {
            System.out.println(
                    "Invalid date or time format."
            );

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void searchAppointment() {

        int id = readInt("Appointment ID: ");

        Appointment appointment =
                appointmentService.searchAppointment(id);

        if (appointment != null) {
            appointment.displayAppointmentDetails();
        } else {
            System.out.println("Appointment not found.");
        }
    }

    private static void cancelAppointment() {

        int id = readInt("Appointment ID: ");

        Appointment appointment =
                appointmentService.searchAppointment(id);

        if (appointment == null) {
            System.out.println("Appointment not found.");
            return;
        }

        appointmentService.cancelAppointment(id);

        System.out.println(
                "Appointment cancellation requested."
        );
    }

    // ================= BILLING MANAGEMENT =================

    private static void billingMenu() {

        int choice;

        do {
            System.out.println("\n--- BILLING MANAGEMENT ---");
            System.out.println("1. Create Bill");
            System.out.println("2. View Bills");
            System.out.println("3. Pay Bill");
            System.out.println("4. Back");

            choice = readInt("Enter choice: ");

            switch (choice) {

                case 1:
                    createBill();
                    break;

                case 2:
                    billingService.viewBills();
                    break;

                case 3:
                    payBill();
                    break;

                case 4:
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);
    }

    private static void createBill() {

        try {
            int billId = readPositiveInt("Bill ID: ");

            int appointmentId =
                    readPositiveInt("Appointment ID: ");

            Appointment appointment =
                    appointmentService.searchAppointment(
                            appointmentId
                    );

            if (appointment == null) {
                System.out.println("Appointment not found.");
                return;
            }

            double amount = readDouble("Amount: ");
            double discount = readDouble("Discount: ");

            if (amount <= 0) {
                System.out.println(
                        "Amount must be greater than zero."
                );
                return;
            }

            if (discount > amount) {
                System.out.println(
                        "Discount cannot exceed amount."
                );
                return;
            }

            Bill bill = new Bill(
                    billId,
                    appointment,
                    amount,
                    discount,
                    amount - discount,
                    PaymentStatus.PENDING
            );

            if (billingService.addBill(bill)) {
                System.out.println("Bill created successfully.");
            } else {
                System.out.println("Bill ID already exists.");
            }

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void payBill() {

        int id = readInt("Bill ID: ");

        Bill bill = billingService.searchBill(id);

        if (bill == null) {
            System.out.println("Bill not found.");
            return;
        }

        System.out.println("1. Cash");
        System.out.println("2. Card");
        System.out.println("3. UPI");

        int choice = readInt("Payment mode: ");

        Payment payment;

        switch (choice) {

            case 1:
                payment = new CashPayment();
                break;

            case 2:
                payment = new CardPayment(
                        readText("Card Number (demo): ")
                );
                break;

            case 3:
                payment = new UPIPayment(
                        readText("UPI ID (demo): ")
                );
                break;

            default:
                System.out.println("Invalid payment mode.");
                return;
        }

        if (billingService.payBill(id, payment)) {
            System.out.println("Payment successful.");
        } else {
            System.out.println("Payment failed.");
        }
    }

    // ================= SEARCH MANAGEMENT =================

    private static void searchMenu() {

        int choice;

        do {
            System.out.println("\n===== SEARCH MANAGEMENT =====");
            System.out.println("1. Search Patient");
            System.out.println("2. Search Doctor");
            System.out.println("3. Search Appointment");
            System.out.println("4. Search Bill");
            System.out.println("5. Back to Main Menu");

            choice = readInt("Enter choice: ");

            switch (choice) {

                case 1:
                    searchPatient();
                    break;

                case 2:
                    searchDoctor();
                    break;

                case 3:
                    searchAppointment();
                    break;

                case 4:
                    searchBill();
                    break;

                case 5:
                    System.out.println(
                            "Returning to Main Menu..."
                    );
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);
    }

    private static void searchBill() {

        int id = readInt("Enter Bill ID: ");

        Bill bill = billingService.searchBill(id);

        if (bill != null) {
            System.out.println("Bill found:");
            System.out.println(bill);
        } else {
            System.out.println("Bill not found.");
        }
    }

    // ================= INPUT METHODS =================

    private static int readInt(String message) {

        while (true) {
            try {
                System.out.print(message);

                return Integer.parseInt(
                        sc.nextLine().trim()
                );

            } catch (NumberFormatException e) {
                System.out.println(
                        "Enter a valid integer."
                );
            }
        }
    }

    private static int readPositiveInt(String message) {

        while (true) {

            int value = readInt(message);

            if (value > 0) {
                return value;
            }

            System.out.println(
                    "Enter a number greater than zero."
            );
        }
    }

    private static double readDouble(String message) {

        while (true) {
            try {
                System.out.print(message);

                double value = Double.parseDouble(
                        sc.nextLine().trim()
                );

                if (Double.isFinite(value) && value >= 0) {
                    return value;
                }

                System.out.println(
                        "Enter a valid non-negative amount."
                );

            } catch (NumberFormatException e) {
                System.out.println(
                        "Enter a valid amount."
                );
            }
        }
    }

    private static String readText(String message) {

        System.out.print(message);

        return sc.nextLine().trim();
    }

    private static boolean readBoolean(String message) {

        while (true) {

            String value = readText(message);

            if (value.equalsIgnoreCase("true")) {
                return true;
            }

            if (value.equalsIgnoreCase("false")) {
                return false;
            }

            System.out.println(
                    "Enter true or false."
            );
        }
    }
}