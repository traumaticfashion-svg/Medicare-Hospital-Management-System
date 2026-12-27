package com.medicare.service;

import com.medicare.model.Patient;
import java.util.ArrayList;

public class PatientService {

    private ArrayList<Patient> patients = new ArrayList<>();

    // Add patient
    public boolean addPatient(Patient patient) {
        if (patient == null) {
            System.out.println("Invalid patient details!");
            return false;
        }

        patients.add(patient);
        System.out.println("Patient registered successfully!");
        return true;
    }

    // View all patients
    public void viewPatients() {
        if (patients.isEmpty()) {
            System.out.println("No patients found!");
            return;
        }

        for (Patient p : patients) {
            p.displayDetails();
        }
    }

    // Search patient
    public Patient searchPatient(int id) {
        for (Patient p : patients) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    // Delete patient
    public boolean deletePatient(int id) {
        Patient patient = searchPatient(id);

        if (patient != null) {
            patients.remove(patient);
            System.out.println("Patient deleted successfully!");
            return true;
        }

        System.out.println("Patient not found!");
        return false;
    }

    // Update patient
    public boolean updatePatient(Patient updatedPatient) {
        for (int i = 0; i < patients.size(); i++) {
            if (patients.get(i).getId() == updatedPatient.getId()) {
                patients.set(i, updatedPatient);
                System.out.println("Patient updated successfully!");
                return true;
            }
        }

        System.out.println("Patient not found!");
        return false;
    }

    // Get patient list for reports
    public ArrayList<Patient> getPatients() {
        return patients;
    }
}