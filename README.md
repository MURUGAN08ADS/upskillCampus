# Java Banking Management System

## Overview
A console-based banking system developed in Java for educational purposes. It demonstrates fundamental banking workflows with simple file-based persistence.

## Features
- Customer registration and PIN-based authentication
- Account creation (Savings/Current) with balance tracking
- Deposit, withdrawal, and transfer operations
- Transaction history with timestamps and descriptions
- File-based data storage using Java serialization
- Admin dashboard for viewing customers, accounts, and transactions

## Technologies
- Java 11+
- Object-Oriented Programming
- File I/O (Serialization)
- Collections Framework

## Project Structure
```
BankingSystem/
├── src/
│   ├── com/banking/main/BankApp.java
│   ├── com/banking/model/Account.java
│   ├── com/banking/model/Customer.java
│   ├── com/banking/model/Transaction.java
│   ├── com/banking/service/BankService.java
│   ├── com/banking/service/TransactionService.java
│   ├── com/banking/service/AuthService.java
│   ├── com/banking/util/FileHandler.java
│   ├── com/banking/util/Validator.java
│   ├── com/banking/util/Constants.java
│   ├── com/banking/exception/InsufficientBalanceException.java
│   └── com/banking/exception/InvalidAccountException.java
├── data/ (auto-created)
│   ├── customers.dat
│   ├── accounts.dat
│   └── transactions.dat
├── pom.xml
└── BankingSystem.iml (IDE helper)
```

## How to Run
1. Compile: `javac -d bin src/com/banking/**/*.java`
2. Run: `java -cp bin com.banking.main.BankApp`

### Maven (optional)
- Compile and run: `mvn clean compile exec:java -Dexec.mainClass=com.banking.main.BankApp`

## Demo Credentials
- Admin password: `admin123`

## Sample Test Cases
1. Customer Registration → Should return Customer ID
2. Login with valid credentials → Should grant access
3. Create Account → Should generate account number
4. Deposit valid amount → Should update balance
5. Withdraw with insufficient balance → Should fail
6. Transfer between accounts → Should update both balances
7. View Transaction History → Should display transactions
8. Check Balance → Should show current balance
