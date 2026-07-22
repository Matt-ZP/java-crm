package com.zpsystems.crm.ui;

import com.zpsystems.crm.domain.person.Gender;
import com.zpsystems.crm.validation.ContactDetailsValidator;
import com.zpsystems.crm.validation.DateOfBirthValidator;
import com.zpsystems.crm.validation.NameValidator;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Scanner;

public class InputReader {

    private static final DateTimeFormatter DOB_FORMAT =
            DateTimeFormatter.ofPattern("uuuu-MM-dd")
                    .withResolverStyle(ResolverStyle.STRICT);

    private final Scanner input;

    public InputReader(Scanner input) {
        this.input = input;
    }

    public String readValidName(String prompt, String fieldName) {

        while (true) {
            String name = readNonEmpty(prompt);

            try {
                return NameValidator.validateAndNormalise(name, fieldName);

            } catch (IllegalArgumentException e) {
                displayError(e.getMessage());
            }
        }
    }

    public String readOptionalName(String prompt, String fieldName) {

        while (true) {
            System.out.print(prompt);

            String name = input.nextLine().trim();

            if (name.isBlank()) {
                return null;
            }

            try {
                return NameValidator.validateAndNormalise(name, fieldName);

            } catch (IllegalArgumentException e) {
                displayError(e.getMessage());
            }
        }
    }

    public LocalDate readDateOfBirth() {

        while (true) {
            System.out.print("Enter date of birth (yyyy-MM-dd): ");

            String dateInput = input.nextLine().trim();

            try {LocalDate dateOfBirth = LocalDate.parse(dateInput, DOB_FORMAT);
                return DateOfBirthValidator.validate(dateOfBirth);

            } catch (DateTimeParseException e) {
                displayError("Invalid date. Use yyyy-MM-dd (e.g. 1990-05-23).");

            } catch (IllegalArgumentException e) {
                displayError(e.getMessage());
            }
        }
    }

    public Gender readGender() {

        while (true) {
            System.out.print("Enter gender (M/F/N/U): ");

            String genderInput = input.nextLine().trim();

            try {
                return Gender.fromInput(genderInput);

            } catch (IllegalArgumentException e) {
                displayError(e.getMessage());
            }
        }
    }

    public String readValidPhone() {

        while (true) {
            System.out.print("Enter phone number (+41... or 079...): ");

            String phone = input.nextLine().trim();

            try {
                return ContactDetailsValidator.validatePhone(phone);

            } catch (IllegalArgumentException e) {
                displayError(e.getMessage());
            }
        }
    }

    public String readValidEmail() {

        while (true) {
            String email = readNonEmpty("Enter email address: ");

            try {
                return ContactDetailsValidator.validateEmail(email);

            } catch (IllegalArgumentException e) {
                displayError(e.getMessage());
            }
        }
    }

    private String readNonEmpty(String prompt) {

        while (true) {
            System.out.print(prompt);
            String value = input.nextLine().trim();

            if (!value.isBlank()) {
                return value;
            }

            displayError("Value cannot be blank. Please try again.");
        }
    }

    private void displayError(String message) {
        System.out.println("⚠️ " + message);
    }
}