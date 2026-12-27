package com.medicare.model;

import com.medicare.enums.AppointmentStatus;
import java.time.LocalDate;
import java.time.LocalTime;

public class Appointment {
    private int appointmentId;
    private Patient patient;
    private Doctor doctor;
    private LocalDate date;
    private LocalTime time;
    private AppointmentStatus status;
    private String reason;

    public Appointment(int appointmentId, Patient patient, Doctor doctor, LocalDate date,
                       LocalTime time, AppointmentStatus status, String reason) {
        if (appointmentId <= 0 || patient == null || doctor == null || date == null || time == null)
            throw new IllegalArgumentException("Invalid appointment details.");
        this.appointmentId = appointmentId; this.patient = patient; this.doctor = doctor;
        this.date = date; this.time = time;
        this.status = status == null ? AppointmentStatus.SCHEDULED : status;
        this.reason = reason == null ? "" : reason;
    }
    public int getAppointmentId() { return appointmentId; }
    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }
    public LocalDate getDate() { return date; }
    public LocalTime getTime() { return time; }
    public AppointmentStatus getStatus() { return status; }
    public String getReason() { return reason; }
    public void setStatus(AppointmentStatus status) { this.status = status; }
    public void displayAppointmentDetails() {
        System.out.println("Appointment ID: " + appointmentId + " | Patient: " + patient.getName() +
                " | Doctor: " + doctor.getName() + " | Date: " + date + " | Time: " + time +
                " | Status: " + status + " | Reason: " + reason);
    }
    @Override public String toString() {
        return "Appointment #" + appointmentId + " | " + patient.getName() + " with Dr. " +
                doctor.getName() + " | " + date + " " + time + " | " + status;
    }
}