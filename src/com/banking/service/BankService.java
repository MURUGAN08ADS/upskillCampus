package com.banking.service;

import com.banking.model.Account;
import com.banking.model.Customer;
import com.banking.model.Transaction;
import com.banking.util.FileHandler;
import java.util.*;
import java.util.stream.Collectors;

public class BankService {
    private Map<String, Account> accounts;
    private Map<String, Customer> customers;
    private List<Transaction> transactions;
    private FileHandler fileHandler;
    private AuthService authService;

    public BankService() {
        fileHandler = new FileHandler();
        authService = new AuthService();
        loadData();
    }

    private void loadData() {
        customers = fileHandler.loadCustomers();
        accounts = fileHandler.loadAccounts();
        transactions = fileHandler.loadTransactions();

        if (customers == null) customers = new HashMap<>();
        if (accounts == null) accounts = new HashMap<>();
        if (transactions == null) transactions = new ArrayList<>();
    }

    private void saveData() {
        fileHandler.saveCustomers(customers);
        fileHandler.saveAccounts(accounts);
        fileHandler.saveTransactions(transactions);
    }

    // Customer Operations
    public String createCustomer(String name, String email,
                                 String phone, String address, String pin) {
        String customerId = "CUST" + System.currentTimeMillis();
        Customer customer = new Customer(customerId, name, email, phone, address, pin);
        customers.put(customerId, customer);
        saveData();
        return customerId;
    }

    public Customer getCustomer(String customerId) {
        return customers.get(customerId);
    }

    // Account Operations
    public String createAccount(String customerId, String accountType, double initialDeposit) {
        if (!customers.containsKey(customerId)) {
            return null;
        }

        String accountNumber = "ACC" + System.currentTimeMillis();
        Account account = new Account(accountNumber, customerId, initialDeposit, accountType);
        accounts.put(accountNumber, account);

        if (initialDeposit > 0) {
            String transId = "TXN" + System.currentTimeMillis();
            Transaction transaction = new Transaction(transId, "SYSTEM",
                    accountNumber, initialDeposit, "DEPOSIT");
            transactions.add(transaction);
        }

        saveData();
        return accountNumber;
    }

    public Account getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }

    public double checkBalance(String accountNumber) {
        Account account = accounts.get(accountNumber);
        return account != null ? account.getBalance() : -1;
    }

    // Transaction Operations
    public boolean deposit(String accountNumber, double amount) {
        Account account = accounts.get(accountNumber);
        if (account == null || amount <= 0) return false;

        account.deposit(amount);
        String transId = "TXN" + System.currentTimeMillis();
        Transaction transaction = new Transaction(transId, "CASH",
                accountNumber, amount, "DEPOSIT");
        transactions.add(transaction);
        saveData();
        return true;
    }

    public boolean withdraw(String accountNumber, double amount) {
        Account account = accounts.get(accountNumber);
        if (account == null || amount <= 0) return false;

        try {
            account.withdraw(amount);
            String transId = "TXN" + System.currentTimeMillis();
            Transaction transaction = new Transaction(transId, accountNumber,
                    "CASH", amount, "WITHDRAWAL");
            transactions.add(transaction);
            saveData();
            return true;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public boolean transfer(String fromAccount, String toAccount, double amount) {
        Account source = accounts.get(fromAccount);
        Account target = accounts.get(toAccount);

        if (source == null || target == null || amount <= 0) return false;
        if (source.getBalance() < amount) return false;

        try {
            source.withdraw(amount);
            target.deposit(amount);

            String transId = "TXN" + System.currentTimeMillis();
            Transaction transaction = new Transaction(transId, fromAccount,
                    toAccount, amount, "TRANSFER");
            transactions.add(transaction);
            saveData();
            return true;
        } catch (Exception e) {
            System.out.println("Transfer failed: " + e.getMessage());
            return false;
        }
    }

    public List<Transaction> getTransactionHistory(String accountNumber) {
        return transactions.stream()
                .filter(t -> t.getFromAccount().equals(accountNumber) ||
                        t.getToAccount().equals(accountNumber))
                .collect(Collectors.toList());
    }

    // Authentication
    public boolean authenticateCustomer(String customerId, String pin) {
        Customer customer = customers.get(customerId);
        return customer != null && customer.authenticate(pin);
    }

    // Admin Functions
    public List<Account> getAllAccounts() {
        return new ArrayList<>(accounts.values());
    }

    public List<Customer> getAllCustomers() {
        return new ArrayList<>(customers.values());
    }

    public List<Transaction> getAllTransactions() {
        return new ArrayList<>(transactions);
    }
}
