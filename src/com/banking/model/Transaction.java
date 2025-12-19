package com.banking.model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Transaction implements Serializable {
    private static final long serialVersionUID = 1L;

    private String transactionId;
    private String fromAccount;
    private String toAccount;
    private double amount;
    private String type; // DEPOSIT, WITHDRAWAL, TRANSFER
    private LocalDateTime timestamp;
    private String description;

    public Transaction(String transactionId, String fromAccount,
                       String toAccount, double amount, String type) {
        this.transactionId = transactionId;
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.amount = amount;
        this.type = type;
        this.timestamp = LocalDateTime.now();
        this.description = generateDescription();
    }

    private String generateDescription() {
        switch (type) {
            case "DEPOSIT":
                return String.format("Deposit of %.2f to %s", amount, toAccount);
            case "WITHDRAWAL":
                return String.format("Withdrawal of %.2f from %s", amount, fromAccount);
            case "TRANSFER":
                return String.format("Transfer of %.2f from %s to %s",
                        amount, fromAccount, toAccount);
            default:
                return "Transaction";
        }
    }

    public String getTransactionId() { return transactionId; }
    public String getFromAccount() { return fromAccount; }
    public String getToAccount() { return toAccount; }
    public double getAmount() { return amount; }
    public String getType() { return type; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public String getDescription() { return description; }

    @Override
    public String toString() {
        return String.format("[%s] %s - %.2f",
                timestamp, description, amount);
    }
}
