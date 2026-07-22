package com.zpsystems.crm.validation;

import java.time.LocalDate;

public class DateOfBirthValidator {

    private DateOfBirthValidator() {
    }

    public static LocalDate validate(LocalDate dateOfBirth) {
        if (dateOfBirth == null) {
            throw new IllegalArgumentException(
                    "Date of birth cannot be blank."
            );
        }

        if (dateOfBirth.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Date of birth cannot be in the future."
            );
        }

        return dateOfBirth;
    }
}

