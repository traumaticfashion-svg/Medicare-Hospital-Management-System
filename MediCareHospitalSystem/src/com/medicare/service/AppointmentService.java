package com.medicare.service;

import java.util.ArrayList;
import com.medicare.model.Appointment;

public class AppointmentService {

    private ArrayList<Appointment> appointments = new ArrayList<>();

    // Add Appointment
    public void addAppointment(Appointment appointment) {

        appointments.add(appointment);

        System.out.println("Appointment added successfully!");
    }

    // View Appointments
    public void viewAppointments() {

        if (appointments.isEmpty()) {
            System.out.println("No appointments found!");
            return;
        }

        System.out.println("Appointment List:");

        for (Appointment a : appointments) {
            System.out.println(a);
        }
    }

    // Search Appointment
    public Appointment searchAppointment(int id) {

        for (Appointment a : appointments) {

            if (a.getAppointmentId() == id) {
                return a;
            }
        }

        return null;
    }

    // Cancel Appointment
    public void cancelAppointment(int id) {

        Appointment a = searchAppointment(id);

        if (a != null) {

            appointments.remove(a);

            System.out.println("Appointment cancelled successfully!");

        } else {

            System.out.println("Appointment not found!");
        }
    }

    // Get Appointment List for Report
    public ArrayList<Appointment> getAppointments() {

        return appointments;
    }
}