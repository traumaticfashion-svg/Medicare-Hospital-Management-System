package com.medicare.model;

public class Doctor extends Person {

    private String specialization;
    private int experience;
    private boolean available;

    // Constructor
    public Doctor(int id, String name, int age,
                  String gender, String phone,
                  String specialization, int experience,
                  boolean available) {

        super(id, name, age, gender, phone);

        this.specialization = specialization;
        this.experience = experience;
        this.available = available;
    }
    // Getters and Setters
    public String getSpecialization() {
        return specialization;
    }
    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
    public int getExperience() {
        return experience;
    }
    public void setExperience(int experience) {
        this.experience = experience;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    // Display doctor details
    public void displayDoctorDetails() {

        super.displayDetails();

        System.out.println("Specialization: " + specialization);
        System.out.println("Experience: " + experience);
        System.out.println("Available: " + available);
    }
}