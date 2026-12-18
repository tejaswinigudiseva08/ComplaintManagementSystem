
package com.cms.util;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class PasswordUtil {

    private static final int ITERATIONS = 210000;

    private static final int KEY_LENGTH = 256;

    private static final int SALT_LENGTH = 16;

    private static final SecureRandom RANDOM = new SecureRandom();

    // Hash the password before storing it
    public static String hashPassword(String password) {

        if (password == null || password.isEmpty()) {
            throw new IllegalArgumentException("Password cannot be empty");
        }

        byte[] salt = new byte[SALT_LENGTH];

        RANDOM.nextBytes(salt);

        byte[] hash = generateHash(password.toCharArray(), salt);

        String encodedSalt = Base64.getEncoder().encodeToString(salt);

        String encodedHash = Base64.getEncoder().encodeToString(hash);

        return ITERATIONS + ":" + encodedSalt + ":" + encodedHash;
    }

    // Verify the entered password during login
    public static boolean verifyPassword(
            String password, String storedPassword) {

        if (password == null || storedPassword == null) {
            return false;
        }

        try {
            String[] parts = storedPassword.split(":", 3);

            if (parts.length != 3) {
                return false;
            }

            int iterations = Integer.parseInt(parts[0]);

            if (iterations < 100000 || iterations > 1000000) {
                return false;
            }

            byte[] salt = Base64.getDecoder().decode(parts[1]);

            byte[] originalHash = Base64.getDecoder().decode(parts[2]);

            if (salt.length != SALT_LENGTH
                    || originalHash.length != KEY_LENGTH / 8) {
                return false;
            }

            byte[] newHash = generateHash(
                    password.toCharArray(), salt, iterations);

            return MessageDigest.isEqual(originalHash, newHash);

        } catch (Exception e) {
            return false;
        }
    }

    // Generate password hash
    private static byte[] generateHash(
            char[] password, byte[] salt) {

        return generateHash(password, salt, ITERATIONS);
    }

    private static byte[] generateHash(
            char[] password, byte[] salt, int iterations) {

        PBEKeySpec spec = new PBEKeySpec(
                password, salt, iterations, KEY_LENGTH);

        try {
            SecretKeyFactory factory =
                    SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

            return factory.generateSecret(spec).getEncoded();

        } catch (Exception e) {
            throw new IllegalStateException(
                    "Password hashing failed", e);

        } finally {
            spec.clearPassword();
            java.util.Arrays.fill(password, '\0');
        }
    }
}
