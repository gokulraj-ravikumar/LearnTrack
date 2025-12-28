package com.airtribe.learntrack.entity;

public class Student extends Person {
    // Fields: id, firstName, lastName, email, batch, active (boolean)
    // Fields from parent class: id, firstName, lastName, email

    private String batch;
    private boolean active;

    public Student(String firstName, String lastName, String batch, boolean active) {
        super(firstName, lastName);
        this.batch = batch;
        this.active = active;
    }

    public Student(String firstName, String lastName, String email, String batch, boolean active) {
        this(firstName, lastName, batch, active);
        this.email = email;
    }

    @Override
    public String getDisplayName() {
        return "Student Name: " + firstName + " " + lastName;
    }

//    @Override
//    public String toString() {
//        return String.format("[Student] Name: %s, id: %d, Email: %s, Batch: %s, isActive: %b", firstName + lastName, id, email, batch, active);
//    }

    @Override
    public String toString() {
        return String.format("ID: %-3d | Name: %-20s | Email: %-25s | Batch: %-5s | Status: %s",
                id, (firstName + " " + lastName), email, batch, (active ? "ACTIVE" : "INACTIVE"));
    }

    // Getters & Setters:

    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
