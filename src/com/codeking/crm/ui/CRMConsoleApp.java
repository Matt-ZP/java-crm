package com.codeking.crm.ui;

import com.codeking.crm.domain.Client;
import com.codeking.crm.domain.ContactDetails;
import com.codeking.crm.domain.Gender;
import com.codeking.crm.domain.Person;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Scanner;

public class CRMConsoleApp {

    // Strict ISO yyyy-MM-dd
    private static final DateTimeFormatter DOB_FMT =
            DateTimeFormatter.ofPattern("uuuu-MM-dd").withResolverStyle(ResolverStyle.STRICT);

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("\n=== New Client Registration ===\n");

        String firstName  = readValidName(input, "Enter first name: ");
        String middleName = readOptionalName(input, "Enter middle name (optional): ");
        String surname    = readValidName(input, "Enter surname: ");
        LocalDate dob     = readDate(input, "Enter date of birth (yyyy-MM-dd): ");
        Gender gender     = readGender(input, "Enter gender (M/F/N/U): ");

        String email = readNonEmpty(input, "Enter email address: ");
        String phone = readValidPhone(input, "Enter phone number (+41… or 079…): ");

        // Build objects
        ContactDetails contact = new ContactDetails(email, phone);
        Client client = new Client(surname, firstName, middleName, dob, gender, contact);

        // Business rule (for now, just throw; later move to a service layer)
        validateAgeRequirements(client);

        System.out.println("\n--- Client Created Successfully ---");
        System.out.println(client);
    }

    // ---------- Input helpers ----------

    private static String readNonEmpty(Scanner input, String prompt){
        while (true) {
            System.out.print(prompt);
            String value = input.nextLine().trim();
            if (!value.isBlank()) return value;
            System.out.println("⚠️  Value cannot be blank. Please try again.");
        }
    }

    private static String readValidName(Scanner in, String prompt) {
        while (true) {
            String name = readNonEmpty(in, prompt);
            try {
                return Person.validateNameForInput(name,
                        prompt.replace("Enter ", "")
                                .replace(" (optional)", "")
                                .replace(":", ""));
            } catch (IllegalArgumentException e) {
                System.out.println("⚠️  " + e.getMessage());
            }
        }
    }

    // Optional name: allow blank; if provided, validate like other names
    private static String readOptionalName(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = in.nextLine().trim();
            if (value.isBlank()) return null; // Person handles optional middle name as null
            try {
                return Person.validateNameForInput(value,
                        prompt.replace("Enter ", "")
                                .replace(" (optional)", "")
                                .replace(":", ""));
            } catch (IllegalArgumentException e) {
                System.out.println("⚠️  " + e.getMessage());
            }
        }
    }

    private static LocalDate readDate(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = input.nextLine().trim();
            try {
                return LocalDate.parse(s, DOB_FMT);
            } catch (DateTimeParseException e) {
                System.out.println("⚠️  Invalid date. Use yyyy-MM-dd (e.g., 1990-05-23).");
            }
        }
    }

    private static Gender readGender(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt);
            String g = in.nextLine().trim();
            try {
                return Gender.fromInput(g);
            } catch (IllegalArgumentException e) {
                System.out.println("⚠️  " + e.getMessage());
            }
        }
    }

    private static String readValidPhone(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            String phone = input.nextLine().trim();
            try {
                // returns pretty format like "+41 79 657 89 97"
                return ContactDetails.validatePhone(phone);
            } catch (IllegalArgumentException e) {
                System.out.println("⚠️  " + e.getMessage());
            }
        }
    }

    // ---------- Business rule (temporary location) ----------
    private static void validateAgeRequirements(Client client) {
        if (client.isBetweenAges(14, 17)) {
            throw new IllegalArgumentException("Minors between 14 and 17 years old require a legal guardian.");
        } else if (client.isMinor()) {
            throw new IllegalArgumentException("Clients under 14 cannot register.");
        }
    }
}