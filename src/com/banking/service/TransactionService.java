package com.banking.service;

import com.banking.model.Transaction;

public class TransactionService {
    public Transaction buildDeposit(String accountNumber, double amount) {
        String transId = "TXN" + System.currentTimeMillis();
        return new Transaction(transId, "CASH", accountNumber, amount, "DEPOSIT");
    }

    public Transaction buildWithdrawal(String accountNumber, double amount) {
        String transId = "TXN" + System.currentTimeMillis();
        return new Transaction(transId, accountNumber, "CASH", amount, "WITHDRAWAL");
    }

    public Transaction buildTransfer(String fromAccount, String toAccount, double amount) {
        String transId = "TXN" + System.currentTimeMillis();
        return new Transaction(transId, fromAccount, toAccount, amount, "TRANSFER");
    }
}
