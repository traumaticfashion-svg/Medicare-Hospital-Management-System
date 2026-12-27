package com.medicare.model;

public class Patient extends Person {
    private String disease, address, bloodGroup;
    public Patient(int id, String name, int age, String gender, String phone,
                   String disease, String address, String bloodGroup) {
        super(id, name, age, gender, phone);
        this.disease = disease; this.address = address; this.bloodGroup = bloodGroup;
    }
    public String getDisease() { return disease; }
    public String getAddress() { return address; }
    public String getBloodGroup() { return bloodGroup; }
    public void setDisease(String disease) { this.disease = disease; }
    public void setAddress(String address) { this.address = address; }
    public void setBloodGroup(String bloodGroup) { this.bloodGroup = bloodGroup; }
    @Override public void displayDetails() {
        super.displayDetails();
        System.out.println("Disease: " + disease + " | Address: " + address + " | Blood group: " + bloodGroup);
    }
    @Override public String toString() { return "Patient #" + getId() + " - " + getName() + " (" + disease + ")"; }
}