
package com.cms.util;

import java.util.regex.Pattern;

public class ValidationUtil {

    // Email validation
    public static boolean isValidEmail(String email) {

        if (email == null || email.trim().isEmpty()) {
            return false;
        }

        String emailPattern =
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

        return Pattern.matches(emailPattern, email.trim());
    }

    // Phone number validation
    public static boolean isValidPhone(String phone) {

        if (phone == null || phone.trim().isEmpty()) {
            return false;
        }

        return phone.matches("^[6-9][0-9]{9}$");
    }

    // Password validation
    public static boolean isValidPassword(String password) {

        return password != null && password.length() >= 8;
    }

    // Check empty or blank values
    public static boolean isNotEmpty(String value) {

        return value != null && !value.trim().isEmpty();
    }

    // Check positive ID
    public static boolean isValidId(int id) {

        return id > 0;
    }

    // Check rating between 1 and 5
    public static boolean isValidRating(int rating) {

        return rating >= 1 && rating <= 5;
    }
}
