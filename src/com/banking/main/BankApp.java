package com.banking.main;

import com.banking.service.BankService;
import com.banking.model.Account;
import com.banking.model.Customer;
import com.banking.model.Transaction;
import java.util.*;

public class BankApp {
    private static BankService bankService;
    private static Scanner scanner;
    private static String currentCustomerId;

    public static void main(String[] args) {
        bankService = new BankService();
        scanner = new Scanner(System.in);

        System.out.println("========================================");
        System.out.println("    JAVA BANKING MANAGEMENT SYSTEM");
        System.out.println("========================================");

        while (true) {
            if (currentCustomerId == null) {
                showMainMenu();
            } else {
                showCustomerMenu();
            }
        }
    }

    private static void showMainMenu() {
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1. Login");
        System.out.println("2. Register as New Customer");
        System.out.println("3. Admin Login");
        System.out.println("4. Exit");
        System.out.print("Select option: ");

        int choice = getIntInput();
        switch (choice) {
            case 1 -> login();
            case 2 -> registerCustomer();
            case 3 -> adminLogin();
            case 4 -> {
                System.out.println("Thank you for using Banking System!");
                System.exit(0);
            }
            default -> System.out.println("Invalid option!");
        }
    }

    private static void showCustomerMenu() {
        System.out.println("\n=== CUSTOMER DASHBOARD ===");
        System.out.println("1. Create New Account");
        System.out.println("2. View Accounts");
        System.out.println("3. Deposit");
        System.out.println("4. Withdraw");
        System.out.println("5. Transfer Funds");
        System.out.println("6. View Transaction History");
        System.out.println("7. Check Balance");
        System.out.println("8. Logout");
        System.out.print("Select option: ");

        int choice = getIntInput();
        switch (choice) {
            case 1 -> createAccount();
            case 2 -> viewAccounts();
            case 3 -> deposit();
            case 4 -> withdraw();
            case 5 -> transfer();
            case 6 -> viewTransactionHistory();
            case 7 -> checkBalance();
            case 8 -> {
                currentCustomerId = null;
                System.out.println("Logged out successfully!");
            }
            default -> System.out.println("Invalid option!");
        }
    }

    private static void login() {
        System.out.print("Enter Customer ID: ");
        String customerId = scanner.nextLine();
        System.out.print("Enter PIN: ");
        String pin = scanner.nextLine();

        if (bankService.authenticateCustomer(customerId, pin)) {
            currentCustomerId = customerId;
            Customer customer = bankService.getCustomer(customerId);
            System.out.println("Welcome, " + customer.getName() + "!");
        } else {
            System.out.println("Invalid credentials!");
        }
    }

    private static void registerCustomer() {
        System.out.println("\n=== NEW CUSTOMER REGISTRATION ===");
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        System.out.print("Enter Phone: ");
        String phone = scanner.nextLine();
        System.out.print("Enter Address: ");
        String address = scanner.nextLine();
        System.out.print("Set PIN (4 digits): ");
        String pin = scanner.nextLine();

        String customerId = bankService.createCustomer(name, email, phone, address, pin);
        if (customerId != null) {
            System.out.println("Registration successful!");
            System.out.println("Your Customer ID: " + customerId);
            System.out.println("Please login to continue.");
        } else {
            System.out.println("Registration failed!");
        }
    }

    private static void createAccount() {
        System.out.println("\n=== CREATE NEW ACCOUNT ===");
        System.out.println("1. Savings Account");
        System.out.println("2. Current Account");
        System.out.print("Select account type: ");
        int typeChoice = getIntInput();

        String accountType = (typeChoice == 1) ? "SAVINGS" : "CURRENT";
        System.out.print("Enter initial deposit amount: ");
        double amount = getDoubleInput();

        String accountNumber = bankService.createAccount(currentCustomerId, accountType, amount);
        if (accountNumber != null) {
            System.out.println("Account created successfully!");
            System.out.println("Account Number: " + accountNumber);
        } else {
            System.out.println("Account creation failed!");
        }
    }

    private static void viewAccounts() {
        System.out.println("\n=== YOUR ACCOUNTS ===");
        List<Account> allAccounts = bankService.getAllAccounts();

        boolean found = false;
        for (Account account : allAccounts) {
            if (account.getAccountHolderId().equals(currentCustomerId)) {
                System.out.println(account);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No accounts found!");
        }
    }

    private static void deposit() {
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine();
        System.out.print("Enter deposit amount: ");
        double amount = getDoubleInput();

        if (bankService.deposit(accNum, amount)) {
            System.out.println("Deposit successful!");
        } else {
            System.out.println("Deposit failed!");
        }
    }

    private static void withdraw() {
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine();
        System.out.print("Enter withdrawal amount: ");
        double amount = getDoubleInput();

        if (bankService.withdraw(accNum, amount)) {
            System.out.println("Withdrawal successful!");
        } else {
            System.out.println("Withdrawal failed!");
        }
    }

    private static void transfer() {
        System.out.print("Enter your Account Number: ");
        String fromAcc = scanner.nextLine();
        System.out.print("Enter recipient Account Number: ");
        String toAcc = scanner.nextLine();
        System.out.print("Enter transfer amount: ");
        double amount = getDoubleInput();

        if (bankService.transfer(fromAcc, toAcc, amount)) {
            System.out.println("Transfer successful!");
        } else {
            System.out.println("Transfer failed!");
        }
    }

    private static void viewTransactionHistory() {
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine();

        List<Transaction> history = bankService.getTransactionHistory(accNum);
        if (history.isEmpty()) {
            System.out.println("No transactions found!");
        } else {
            System.out.println("\n=== TRANSACTION HISTORY ===");
            for (Transaction txn : history) {
                System.out.println(txn);
            }
        }
    }

    private static void checkBalance() {
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine();

        double balance = bankService.checkBalance(accNum);
        if (balance >= 0) {
            System.out.printf("Current Balance: %.2f%n", balance);
        } else {
            System.out.println("Account not found!");
        }
    }

    private static void adminLogin() {
        System.out.print("Enter Admin Password: ");
        String password = scanner.nextLine();

        if ("admin123".equals(password)) {
            showAdminMenu();
        } else {
            System.out.println("Invalid admin password!");
        }
    }

    private static void showAdminMenu() {
        while (true) {
            System.out.println("\n=== ADMIN DASHBOARD ===");
            System.out.println("1. View All Customers");
            System.out.println("2. View All Accounts");
            System.out.println("3. View All Transactions");
            System.out.println("4. Back to Main Menu");
            System.out.print("Select option: ");

            int choice = getIntInput();
            switch (choice) {
                case 1 -> {
                    System.out.println("\n=== ALL CUSTOMERS ===");
                    for (Customer cust : bankService.getAllCustomers()) {
                        System.out.println(cust);
                    }
                }
                case 2 -> {
                    System.out.println("\n=== ALL ACCOUNTS ===");
                    for (Account acc : bankService.getAllAccounts()) {
                        System.out.println(acc);
                    }
                }
                case 3 -> {
                    System.out.println("\n=== ALL TRANSACTIONS ===");
                    for (Transaction txn : bankService.getAllTransactions()) {
                        System.out.println(txn);
                    }
                }
                case 4 -> { return; }
                default -> System.out.println("Invalid option!");
            }
        }
    }

    private static int getIntInput() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static double getDoubleInput() {
        try {
            return Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
