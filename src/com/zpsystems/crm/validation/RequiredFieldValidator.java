package com.zpsystems.crm.validation;

public final class RequiredFieldValidator {

    private RequiredFieldValidator() {
    }

    public static <T> T validate(
            T value,
            String fieldName
    ) {
        if (value == null) {
            throw new IllegalArgumentException(
                    fieldName + " is required and cannot be null"
            );
        }

        return value;
    }
}

