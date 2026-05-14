package web.service;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.HashSet;
import java.util.Set;

public class RegistrationService {

    private static Set<String> registeredUsers = new HashSet<String>();

    public static String register(
            String username,
            String password,
            String confirmPassword,
            String fName,
            String lName,
            String email,
            String dob) {

        if (username == null || password == null || confirmPassword == null ||
                fName == null || lName == null || email == null || dob == null) {
            return "Registration failed: fields cannot be null.";
        }

        if (username.trim().isEmpty() || password.trim().isEmpty() ||
                confirmPassword.trim().isEmpty() || fName.trim().isEmpty() ||
                lName.trim().isEmpty() || email.trim().isEmpty() || dob.trim().isEmpty()) {
            return "Registration failed: all fields are required.";
        }

        if (username.length() < 4) {
            return "Registration failed: username must be at least 4 characters.";
        }

        if (password.length() < 6) {
            return "Registration failed: password must be at least 6 characters.";
        }

        if (!password.equals(confirmPassword)) {
            return "Registration failed: passwords do not match.";
        }

        if (!email.contains("@") || !email.contains(".")) {
            return "Registration failed: invalid email format.";
        }

        try {
            LocalDate.parse(dob);
        } catch (DateTimeParseException e) {
            return "Registration failed: date of birth must be in yyyy-mm-dd format.";
        }

        if (registeredUsers.contains(username)) {
            return "Registration failed: username already exists.";
        }

        registeredUsers.add(username);
        return "Registration successful.";
    }

    public static void clearUsers() {
        registeredUsers.clear();
    }
}