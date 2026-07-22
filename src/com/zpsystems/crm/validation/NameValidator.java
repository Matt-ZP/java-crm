package com.zpsystems.crm.validation;

public final class NameValidator {

    private NameValidator() {
    }

    public static String validateAndNormalise(
            String name,
            String fieldName
    ) {
        String normalisedName = requireNonBlank(name, fieldName)
                .trim()
                .toLowerCase();

        if (!isValidName(normalisedName)) {
            throw new IllegalArgumentException(
                    fieldName
                            + " must contain only letters, spaces, apostrophes or hyphens "
                            + "and be at least 2 characters."
            );
        }

        return capitaliseName(normalisedName);
    }

    private static String requireNonBlank(
            String value,
            String fieldName
    ) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(
                    fieldName + " is required and cannot be blank"
            );
        }

        return value;
    }

    private static boolean isValidName(String name) {
        return name.matches("[A-Za-zÀ-ÿ'\\-\\s]{2,}");
    }

    private static String capitaliseName(String input) {
        input = input
                .toLowerCase()
                .trim()
                .replaceAll("\\s+", " ");

        String[] parts = input.split(" ");

        for (int i = 0; i < parts.length; i++) {
            parts[i] = capitaliseSegment(parts[i], '-');
            parts[i] = capitaliseSegment(parts[i], '\'');
        }

        return String.join(" ", parts);
    }

    private static String capitaliseSegment(
            String input,
            char separator
    ) {
        String[] segments = input.split("\\" + separator);

        for (int i = 0; i < segments.length; i++) {
            if (!segments[i].isEmpty()) {
                segments[i] = Character.toUpperCase(
                        segments[i].charAt(0)
                ) + segments[i].substring(1);
            }
        }

        return String.join(
                String.valueOf(separator),
                segments
        );
    }
}