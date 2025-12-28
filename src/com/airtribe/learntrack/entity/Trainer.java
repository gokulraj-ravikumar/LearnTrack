package com.airtribe.learntrack.entity;

public class Trainer extends Person {

    private String specialization;

    public Trainer(String firstName, String lastName) {
        super(firstName, lastName);
    }

    public Trainer(String firstName, String lastName, String email) {
        super(firstName, lastName, email);
    }

    public Trainer(String firstName, String lastName, String email, String specialization) {
        this(firstName, lastName, email);
        this.specialization = specialization;
    }

    @Override
    public String getDisplayName() {
        return "Trainer Name: " + firstName + " " + lastName;
    }

    // Getters & Setters:

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
}
