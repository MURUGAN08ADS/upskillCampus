package com.banking.model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Account implements Serializable {
    private static final long serialVersionUID = 1L;

    private String accountNumber;
    private String accountHolderId;
    private double balance;
    private String accountType; // SAVINGS, CURRENT
    private LocalDateTime createdAt;
    private boolean isActive;

    public Account(String accountNumber, String accountHolderId,
                   double balance, String accountType) {
        this.accountNumber = accountNumber;
        this.accountHolderId = accountHolderId;
        this.balance = balance;
        this.accountType = accountType;
        this.createdAt = LocalDateTime.now();
        this.isActive = true;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolderId() { return accountHolderId; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
    public String getAccountType() { return accountType; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) throws Exception {
        if (amount > balance) {
            throw new Exception("Insufficient balance");
        }
        if (amount <= 0) {
            throw new Exception("Invalid amount");
        }
        balance -= amount;
    }

    @Override
    public String toString() {
        return String.format("Account[No: %s, Holder: %s, Balance: %.2f, Type: %s]",
                accountNumber, accountHolderId, balance, accountType);
    }
}
