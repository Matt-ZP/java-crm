package com.zpsystems.crm.domain.person;

public enum Gender {
    MALE("Male", "M"),
    FEMALE("Female", "F"),
    NON_BINARY("Non-binary", "N"),
    UNSPECIFIED("Unspecified", "U");

    private final String label;
    private final String shortCode;

    Gender(String label, String shortCode) {
        this.label = label;
        this.shortCode = shortCode;
    }

    public String label()     {
        return label;
    }
    public String shortCode() {
        return shortCode;
    }

    /** Accepts M/F/N/U or full words (case-insensitive). */
    public static Gender fromInput(String input) {
        if (input == null) throw new IllegalArgumentException("Gender cannot be null");
        String s = input.trim().toUpperCase();
        switch (s) {
            case "M", "MALE" -> {
                return MALE;
            }
            case "F", "FEMALE" -> {
                return FEMALE;
            }
            case "N", "NB", "NONBINARY", "NON-BINARY", "NON BINARY" -> {
                return NON_BINARY;
            }
            case "U", "UNSPECIFIED", "PREFER NOT TO SAY", "PREFER NOT TO DISCLOSE" -> {
                return UNSPECIFIED;}
            default -> throw new IllegalArgumentException("Enter M/F/N/U or Male/Female/Non-binary/Unspecified");
        }
    }

    @Override public String toString() {
        return label;
    }
}