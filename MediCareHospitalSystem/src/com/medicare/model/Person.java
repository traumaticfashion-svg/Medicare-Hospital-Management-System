package com.medicare.model;
public abstract class Person {
    private int id;
    private String name;
    private int age;
    private String gender;
    private String phone;

    public Person(int id, String name, int age, String gender, String phone) {
        if (id <= 0 || name == null || name.isBlank() || age <= 0 || phone == null || phone.isBlank()) {
            throw new IllegalArgumentException("Invalid person details.");
        }
        this.id = id; this.name = name; this.age = age; this.gender = gender; this.phone = phone;
    }
    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getGender() { return gender; }
    public String getPhone() { return phone; }
    public void setName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name required."); this.name = name; }
    public void setAge(int age) {
        if (age <= 0) throw new IllegalArgumentException("Age must be positive."); this.age = age; }
    public void setGender(String gender) {
        this.gender = gender; }
    public void setPhone(String phone) {
        if (phone == null || phone.isBlank()) throw new IllegalArgumentException("Phone required."); this.phone = phone; }
    public void displayDetails() {
        System.out.println("ID: " + id + " | Name: " + name + " | Age: " + age +
                " | Gender: " + gender + " | Phone: " + phone);
    }
}