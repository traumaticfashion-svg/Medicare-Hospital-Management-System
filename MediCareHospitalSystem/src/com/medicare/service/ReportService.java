package com.medicare.service;
import java.util.ArrayList;
import java.util.Collection;

import com.medicare.model.Patient;
import com.medicare.model.Doctor;
import com.medicare.model.Appointment;
import com.medicare.model.Bill;

public class ReportService {

    private PatientService patientService;
    private DoctorService doctorService;
    private AppointmentService appointmentService;
    private BillingService billingService;

    // Constructor
    public ReportService(
            PatientService patientService,
            DoctorService doctorService,
            AppointmentService appointmentService,
            BillingService billingService) {

        this.patientService = patientService;
        this.doctorService = doctorService;
        this.appointmentService = appointmentService;
        this.billingService = billingService;
    }

    // Patient Report
    public void generatePatientReport() {

        ArrayList<Patient> patients =
                patientService.getPatients();

        System.out.println("\n===== PATIENT REPORT =====");
        System.out.println("Total Patients: " + patients.size());

        if (patients.isEmpty()) {
            System.out.println("No patients found!");
            return;
        }

        for (Patient p : patients) {
            p.displayDetails();
        }
    }

    // Doctor Report
    public void generateDoctorReport() {

        Collection<Doctor> doctors =
                doctorService.getAllDoctors();

        System.out.println("\n===== DOCTOR REPORT =====");
        System.out.println("Total Doctors: " + doctors.size());

        if (doctors.isEmpty()) {
            System.out.println("No doctors found!");
            return;
        }

        for (Doctor d : doctors) {
            d.displayDoctorDetails();
        }
    }

    // Appointment Report
    public void generateAppointmentReport() {

        ArrayList<Appointment> appointments =
                appointmentService.getAppointments();

        System.out.println("\n===== APPOINTMENT REPORT =====");
        System.out.println("Total Appointments: " + appointments.size());

        if (appointments.isEmpty()) {
            System.out.println("No appointments found!");
            return;
        }

        for (Appointment a : appointments) {
            a.displayAppointmentDetails();
        }
    }

    // Billing Report
    public void generateBillingReport() {

        ArrayList<Bill> bills =
                billingService.getBills();

        System.out.println("\n===== BILLING REPORT =====");
        System.out.println("Total Bills: " + bills.size());

        if (bills.isEmpty()) {
            System.out.println("No bills found!");
            return;
        }

        for (Bill b : bills) {
            System.out.println(b);
        }

        System.out.println(
                "Total Revenue: Rs. " +
                        billingService.getTotalRevenue()
        );
    }

    // Generate All Reports
    public void generateAllReports() {

        System.out.println("\n");
        System.out.println("==================================");
        System.out.println("     MEDICARE HOSPITAL REPORTS");
        System.out.println("==================================");

        generatePatientReport();

        generateDoctorReport();

        generateAppointmentReport();

        generateBillingReport();

        System.out.println("\n==================================");
        System.out.println("       REPORT GENERATION DONE");
        System.out.println("==================================");
    }
}