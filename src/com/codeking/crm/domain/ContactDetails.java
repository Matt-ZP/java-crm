package com.codeking.crm.domain;

public class ContactDetails {
    private String email;
    private String phone;

    // Constructor
    public ContactDetails(String email, String phone) {
        this.email = validateEmail(email);
        this.phone = validatePhone(phone);
    }

    // Getters and setters
    public String getEmail() {return email;}
    public void setEmail(String email) {
        this.email = validateEmail(email);
    }

    public String getPhone() {return phone;}
    public void setPhone(String phone) {
        this.phone = validatePhone(phone);   // now stores “+41 79 657 89 97”
    }

    // Validation methods
    private String validateEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email cannot be blank.");
        }
        return email.trim().toLowerCase();
    }

    public static String validatePhone(String phone) {
        if (phone == null || phone.isBlank()) {
            throw new IllegalArgumentException("Phone number cannot be blank");
        }

        // Remove all spaces
        String raw = phone.trim().replaceAll("\\s+", "");

        // Accept:
        // +41XXXXXXXXX   (11 chars)
        // 0041XXXXXXXXX  (13 chars)
        // 41XXXXXXXXX    (11 chars, no +)
        // 0XXXXXXXXX     (10 chars, national)
        if (raw.matches("^\\+41\\d{9}$")) {
            return prettyFormatSwiss(raw.substring(3)); // strip +41
        } else if (raw.matches("^0041\\d{9}$")) {
            return prettyFormatSwiss(raw.substring(4)); // strip 0041
        } else if (raw.matches("^41\\d{9}$")) {
            return prettyFormatSwiss(raw.substring(2)); // strip 41
        } else if (raw.matches("^0\\d{9}$")) {
            return prettyFormatSwiss(raw.substring(1)); // strip leading 0
        } else {
            throw new IllegalArgumentException(
                    "Invalid phone format. Example: +41 79 657 89 97 or 079 657 89 97"
            );
        }
    }

    /** Take the 9 local digits (e.g., 796578997) and return '+41 79 657 89 97'. */
    private static String prettyFormatSwiss(String nineDigits) {
        if (!nineDigits.matches("^\\d{9}$")) {
            throw new IllegalArgumentException("Phone must have 9 digits after the country code");
        }
        String op = nineDigits.substring(0, 2); // 79
        String p1 = nineDigits.substring(2, 5); // 657
        String p2 = nineDigits.substring(5, 7); // 89
        String p3 = nineDigits.substring(7, 9); // 97
        return "+41 " + op + " " + p1 + " " + p2 + " " + p3;
    }

    @Override
    public String toString() {
        return "Email: " + email + ", Phone: " + phone;
    }

    }
