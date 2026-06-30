package com.ncs.entity;

public class Student extends Person {
    private String batch;
    private boolean active;

    // Constructor with email
    public Student(int id, String firstName, String lastName, String email, String batch) {
        super(id, firstName, lastName, email); // Calls the Person constructor
        this.batch = batch;
        this.active = true; // New students are active by default
    }

    // Constructor without email
    public Student(int id, String firstName, String lastName, String batch) {
        super(id, firstName, lastName, "Not Provided"); // Default email text
        this.batch = batch;
        this.active = true;
    }

    // Getters and Setters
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
    @Override
    public String getDisplayName() {
        return super.getDisplayName() + " [Batch: " + batch + "]";
    }
}