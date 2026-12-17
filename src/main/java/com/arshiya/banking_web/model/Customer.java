package com.arshiya.banking_web.model;

public class Customer {

    private int customerId;
    private String name;

    // Default constructor
    public Customer() {
    }

    // Constructor with values
    public Customer(int customerId, String name) {
        this.customerId = customerId;
        this.name = name;
    }

    // Getter for customerId
    public int getCustomerId() {
        return customerId;
    }

    // Setter for customerId
    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }
}

