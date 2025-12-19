package com.banking.util;

import java.util.regex.Pattern;

public class Validator {
    public static boolean isValidEmail(String email) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
        return Pattern.matches(emailRegex, email);
    }

    public static boolean isValidPhone(String phone) {
        return phone.matches("\\d{10}");
    }

    public static boolean isValidPin(String pin) {
        return pin.matches("\\d{4}");
    }

    public static boolean isValidAmount(double amount) {
        return amount > 0;
    }
}
