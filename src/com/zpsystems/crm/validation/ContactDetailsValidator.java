package com.zpsystems.crm.validation;

public class ContactDetailsValidator {

    private ContactDetailsValidator() {
    }

    public static String validateEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException(
                    "Email cannot be blank."
            );
        }

        String normalisedEmail = email
                .trim()
                .toLowerCase();

        if (!normalisedEmail.matches(
                "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
        )) {
            throw new IllegalArgumentException(
                    "Invalid email address."
            );
        }

        return normalisedEmail;
    }

    public static String validatePhone(String phone) {

        if (phone == null || phone.isBlank()) {
            throw new IllegalArgumentException("Phone number cannot be blank");
        }

        // Remove all spaces
        String raw = phone.trim().replaceAll("\\s+", "");

        // Accept:
        // +41XXXXXXXXX
        // 0041XXXXXXXXX
        // 41XXXXXXXXX
        // 0XXXXXXXXX
        if (raw.matches("^\\+41\\d{9}$")) {
            return prettyFormatSwiss(raw.substring(3));
        }

        if (raw.matches("^0041\\d{9}$")) {
            return prettyFormatSwiss(raw.substring(4));
        }

        if (raw.matches("^41\\d{9}$")) {
            return prettyFormatSwiss(raw.substring(2));
        }

        if (raw.matches("^0\\d{9}$")) {
            return prettyFormatSwiss(raw.substring(1));
        }

        throw new IllegalArgumentException(
                "Invalid phone format. Example: "
                        + "+41 79 657 89 97 or 079 657 89 97"
        );
    }

    private static String prettyFormatSwiss(String nineDigits) {
        if (!nineDigits.matches("^\\d{9}$")) {
            throw new IllegalArgumentException(
                    "Phone must have 9 digits after the country code"
            );
        }

        String operatorCode = nineDigits.substring(0, 2);
        String firstPart = nineDigits.substring(2, 5);
        String secondPart = nineDigits.substring(5, 7);
        String thirdPart = nineDigits.substring(7, 9);

        return "+41 "
                + operatorCode
                + " "
                + firstPart
                + " "
                + secondPart
                + " "
                + thirdPart;
    }
}

