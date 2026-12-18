package com.cms.util;

import java.io.Console;
import java.util.Scanner;
import com.cms.dao.UserDaoImpl;
import com.cms.model.User;

/**
 * Run once from Eclipse as a Java application to create a privileged account.
 * Arguments: ADMIN|STAFF "Full Name" name@admin.com|name@staff.com
 * Password is read interactively and stored using the application's PBKDF2 hash.
 */
public final class AccountProvisioner {
    private AccountProvisioner() { }

    public static void main(String[] args) throws Exception {
        if (args.length < 3) {
            System.out.println("Usage: AccountProvisioner ADMIN|STAFF \"Full Name\" name@admin.com|name@staff.com");
            return;
        }
        String role = args[0].trim().toUpperCase(java.util.Locale.ROOT);
        String fullName = args[1].trim();
        String email = args[2].trim().toLowerCase(java.util.Locale.ROOT);
        if (!"ADMIN".equals(role) && !"STAFF".equals(role)) {
            throw new IllegalArgumentException("Role must be ADMIN or STAFF.");
        }
        String requiredSuffix = "ADMIN".equals(role) ? "@admin.com" : "@staff.com";
        if (!email.matches("^[a-z0-9._%+-]+" + java.util.regex.Pattern.quote(requiredSuffix) + "$")) {
            throw new IllegalArgumentException("Email must end with " + requiredSuffix);
        }
        Console console = System.console();
        char[] password;
        if (console != null) {
            password = console.readPassword("Password (minimum 8 characters): ");
        } else {
            System.out.print("Password (minimum 8 characters): ");
            password = new Scanner(System.in).nextLine().toCharArray();
        }
        if (password == null || password.length < 8) {
            throw new IllegalArgumentException("Password must contain at least 8 characters.");
        }
        User user = new User();
        user.setFullName(fullName);
        user.setEmail(email);
        user.setPassword(PasswordUtil.hashPassword(new String(password)));
        user.setRole(role);
        user.setActive(true);
        java.util.Arrays.fill(password, '\0');
        if (!new UserDaoImpl().save(user)) {
            throw new IllegalStateException("Account was not created.");
        }
        System.out.println(role + " account created: " + email);
    }
}
