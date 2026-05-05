package org.example;

public class EmailValidator {

    public static boolean isValid(String email) {
        if (email == null) {
            return false;
        }

        // Basic regex: must contain one @, at least one dot after @, no double dots
        String regex = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

        // Reject double dots anywhere
        if (email.contains("..")) {
            return false;
        }

        return email.matches(regex);
    }
}
