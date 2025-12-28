package com.airtribe.learntrack.entity;

import com.airtribe.learntrack.util.IdGenerator;

public abstract class Person {
    // Fields: id, firstName, lastName, email
    protected final int id;
    protected String firstName;
    protected String lastName;
    protected String email;

    public Person(String firstName, String lastName) {
        this.id = IdGenerator.generatePersonID();
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public Person(String firstName, String lastName, String email) {
        this(firstName, lastName);
        this.email = email;
    }

    protected String getDisplayName() {
        return "Person Name: " + firstName + " " + lastName;
    }

    // Getters & Setters:

    public int getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
