package com.banking.model;

import java.io.Serializable;

public class Customer implements Serializable {
    private static final long serialVersionUID = 1L;

    private String customerId;
    private String name;
    private String email;
    private String phone;
    private String address;
    private String pin; // For authentication

    public Customer(String customerId, String name, String email,
                    String phone, String address, String pin) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.pin = pin;
    }

    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }
    public String getPin() { return pin; }
    public void setPin(String pin) { this.pin = pin; }

    public boolean authenticate(String inputPin) {
        return this.pin.equals(inputPin);
    }

    @Override
    public String toString() {
        return String.format("Customer[ID: %s, Name: %s, Email: %s]",
                customerId, name, email);
    }
}
