package com.banking.util;

import com.banking.model.Account;
import com.banking.model.Customer;
import com.banking.model.Transaction;
import java.io.*;
import java.util.*;

public class FileHandler {
    private static final String CUSTOMER_FILE = "data/customers.dat";
    private static final String ACCOUNT_FILE = "data/accounts.dat";
    private static final String TRANSACTION_FILE = "data/transactions.dat";

    public FileHandler() {
        // Create data directory if it doesn't exist
        File dataDir = new File("data");
        if (!dataDir.exists()) {
            dataDir.mkdir();
        }
    }

    // Save methods
    public void saveCustomers(Map<String, Customer> customers) {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(CUSTOMER_FILE))) {
            oos.writeObject(customers);
        } catch (IOException e) {
            System.out.println("Error saving customers: " + e.getMessage());
        }
    }

    public void saveAccounts(Map<String, Account> accounts) {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(ACCOUNT_FILE))) {
            oos.writeObject(accounts);
        } catch (IOException e) {
            System.out.println("Error saving accounts: " + e.getMessage());
        }
    }

    public void saveTransactions(List<Transaction> transactions) {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(TRANSACTION_FILE))) {
            oos.writeObject(transactions);
        } catch (IOException e) {
            System.out.println("Error saving transactions: " + e.getMessage());
        }
    }

    // Load methods with proper generic casting
    @SuppressWarnings("unchecked")
    public Map<String, Customer> loadCustomers() {
        File file = new File(CUSTOMER_FILE);
        if (!file.exists()) return new HashMap<>();
        
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(file))) {
            Object obj = ois.readObject();
            if (obj instanceof Map) {
                return (Map<String, Customer>) obj;
            }
            return new HashMap<>();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading customers: " + e.getMessage());
            return new HashMap<>();
        }
    }

    @SuppressWarnings("unchecked")
    public Map<String, Account> loadAccounts() {
        File file = new File(ACCOUNT_FILE);
        if (!file.exists()) return new HashMap<>();
        
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(file))) {
            Object obj = ois.readObject();
            if (obj instanceof Map) {
                return (Map<String, Account>) obj;
            }
            return new HashMap<>();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading accounts: " + e.getMessage());
            return new HashMap<>();
        }
    }

    @SuppressWarnings("unchecked")
    public List<Transaction> loadTransactions() {
        File file = new File(TRANSACTION_FILE);
        if (!file.exists()) return new ArrayList<>();
        
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(file))) {
            Object obj = ois.readObject();
            if (obj instanceof List) {
                return (List<Transaction>) obj;
            }
            return new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading transactions: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}