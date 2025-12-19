package com.banking.service;

public class AuthService {
    private static final String ADMIN_PASSWORD = "admin123";

    public boolean authenticateAdmin(String password) {
        return ADMIN_PASSWORD.equals(password);
    }
}
