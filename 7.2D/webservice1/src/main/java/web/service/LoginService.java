package web.service;

import java.util.HashMap;
import java.util.Map;

public class LoginService {

    private static Map<String, String[]> userDatabase = new HashMap<>();

    static {
        clearDatabase();
    }

    public static void clearDatabase() {
        userDatabase.clear();

        // username -> {password, dob}
        userDatabase.put("ahsan", new String[]{"ahsan_pass", "1990-05-15"});
        userDatabase.put("john", new String[]{"john123", "1985-08-22"});
        userDatabase.put("jane", new String[]{"jane456", "2000-12-01"});
    }

    public static boolean login(String username, String password, String dob) {

        // Null validation
        if (username == null || password == null || dob == null) {
            return false;
        }

        // Trim inputs
        username = username.trim();
        password = password.trim();
        dob = dob.trim();

        // Empty validation
        if (username.isEmpty() || password.isEmpty() || dob.isEmpty()) {
            return false;
        }

        // Username format validation
        if (!username.matches("^[a-zA-Z0-9]+$")) {
            return false;
        }

        // DOB format validation (yyyy-mm-dd)
        if (!dob.matches("^\\d{4}-\\d{2}-\\d{2}$")) {
            return false;
        }

        // Check user exists
        if (!userDatabase.containsKey(username)) {
            return false;
        }

        String[] userData = userDatabase.get(username);
        String storedPassword = userData[0];
        String storedDob = userData[1];

        return storedPassword.equals(password) && storedDob.equals(dob);
    }
}