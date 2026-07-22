package com.zpsystems.crm.ui;

import com.zpsystems.crm.domain.contact.ContactDetails;
import com.zpsystems.crm.domain.person.Client;
import com.zpsystems.crm.domain.person.Gender;
import com.zpsystems.crm.validation.AgeValidator;

import java.time.LocalDate;
import java.util.Scanner;

public class CRMConsoleApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        InputReader input = new InputReader(scanner);

        System.out.println("\n=== New Client Registration ===\n");

        String firstName = input.readValidName("Enter first name: ", "First name");
        String middleName = input.readOptionalName("Enter middle name (optional): ", "Middle name");
        String surname = input.readValidName("Enter surname: ", "Surname");

        LocalDate dateOfBirth = input.readDateOfBirth();
        Gender gender = input.readGender();
        String email = input.readValidEmail();
        String phone = input.readValidPhone();

        ContactDetails contactDetails = new ContactDetails(email, phone);

        Client client = new Client(
                surname,
                firstName,
                middleName,
                dateOfBirth,
                gender,
                contactDetails
        );

        try {
            AgeValidator.validate(client);

            System.out.println("\n--- Client Created Successfully ---");
            System.out.println(client);

        } catch (IllegalArgumentException e) {
            System.out.println("\n⚠️ " + e.getMessage());
        }

        scanner.close();
    }
}