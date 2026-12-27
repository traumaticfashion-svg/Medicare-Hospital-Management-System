package com.medicare.exception;

public class HospitalException extends Exception {

    // Constructor
    public HospitalException(String message) {
        super(message);
    }

    // Check patient
    public static void checkPatient(Object patient)
            throws HospitalException {
        if (patient == null) {
            throw new HospitalException("Patient not found!");
        }
    }

    // Check doctor
    public static void checkDoctor(Object doctor)
            throws HospitalException {
        if (doctor == null) {
            throw new HospitalException("Doctor not found!");
        }
    }

    // Check appointment
    public static void checkAppointment(Object appointment)
            throws HospitalException {
        if (appointment == null) {
            throw new HospitalException("Appointment not found!");
        }
    }

    // Check bill
    public static void checkBill(Object bill)
            throws HospitalException {
        if (bill == null) {
            throw new HospitalException("Bill not found!");
        }
    }
}