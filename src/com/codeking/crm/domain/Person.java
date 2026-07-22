package com.codeking.crm.domain;

import java.time.LocalDate;
import java.time.Period;

public abstract class Person {
    private String surname;
    private String firstName;
    private String middleName; // optional
    private LocalDate dateOfBirth;
    private Gender gender;

    // Constructor
    public Person(String surname, String firstName, String middleName, LocalDate dateOfBirth, Gender gender) {
        this.surname     = normaliseAndValidateName(surname, "Surname");
        this.firstName   = normaliseAndValidateName(firstName, "First name");
        this.middleName  = (middleName == null || middleName.isBlank())
                ? null
                : normaliseAndValidateName(middleName, "Middle name");
        this.dateOfBirth = validateDob(dateOfBirth);
        this.gender      = required(gender, "Gender");
    }

    // Getters and setters
    public String getSurname() { return surname; }
    public void setSurname(String surname) {
        this.surname = normaliseAndValidateName(surname, "Surname"); }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) {
        this.firstName = normaliseAndValidateName(firstName, "First name"); }

    public String getMiddleName() { return middleName; }
    public void setMiddleName(String middleName) {
        this.middleName = (middleName == null || middleName.isBlank())
                ? null
                : normaliseAndValidateName(middleName, "Middle name");
    }

    public String getFullName() {
        return (middleName == null || middleName.isBlank())
                ? firstName + " " + surname
                : firstName + " " + middleName + " " + surname;
    }

    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = validateDob(dateOfBirth); }

    public Gender getGender() { return gender; }
    public void setGender(Gender gender) {
        this.gender = required(gender, "Gender"); }

    public int getAge() {
        return Period.between(dateOfBirth, LocalDate.now()).getYears();
    }

    /** Total months since DOB (years*12 + months part). */
    public int getAgeInMonths() {
        Period p = Period.between(dateOfBirth, LocalDate.now());
        return p.getYears() * 12 + p.getMonths();
    }

    // Helper methods
    protected static <T> T required(T value, String fieldName) {
        if (value == null) throw new IllegalArgumentException(fieldName + " is required and cannot be null");
        return value;
    }

    protected static String requiredNonBlank(String value, String fieldName) {
        if (value == null || value.isBlank())
            throw new IllegalArgumentException(fieldName + " is required and cannot be blank");
        return value;
    }

    private static String normaliseAndValidateName(String raw, String fieldName) {
        String s = requiredNonBlank(raw, fieldName).trim().toLowerCase();
        if (!isValidName(s)) {
            throw new IllegalArgumentException(
                    fieldName + " must contain only letters (optionally ' or - or spaces) and be at least 2 characters."
            );
        }
        return capitaliseName(s);
    }

    public static String validateNameForInput(String name, String fieldName){
        return normaliseAndValidateName(name, fieldName);
    }

    private static boolean isValidName(String name) {
        return name.matches("[A-Za-zÀ-ÿ'\\-\\s]{2,}");
    }

    // Capitalise first letter of each segment split by space and hyphen
    private static String capitaliseName(String input) {
        input = input.toLowerCase().trim().replaceAll("\\s+", " ");
        String[] parts = input.split(" ");
        for (int i = 0; i < parts.length; i++) {
            String p = parts[i];
            if (p.contains("-")) {
                String[] hyphenParts = p.split("-");
                for (int j = 0; j < hyphenParts.length; j++) {
                    if (!hyphenParts[j].isEmpty())
                        hyphenParts[j] = hyphenParts[j].substring(0,1).toUpperCase()
                                + hyphenParts[j].substring(1);
                }
                parts[i] = String.join("-", hyphenParts);
            } else if (!p.isEmpty()) {
                parts[i] = p.substring(0,1).toUpperCase() + p.substring(1);
            }
        }
        return String.join(" ", parts);
    }

    private static LocalDate validateDob(LocalDate date) {
        if (date == null) throw new IllegalArgumentException("Date of birth cannot be blank.");
        if (date.isAfter(LocalDate.now()))
            throw new IllegalArgumentException("Date of birth cannot be in the future.");
        return date;
    }

    // Age categories & helpers
    public String getAgeCategory() {
        int age = getAge();
        if (age < 0) throw new IllegalArgumentException("Age cannot be negative");
        if (age == 0) return "Infant (" + getAgeInMonths() + " months old)";
        if (age < 18) return "Under 18 / Minor";
        if (age < 65) return "Adult";
        return "Senior (65+)";
    }

    public boolean isMinor() {
        return getAge() < 18; }
    public boolean isAdult() {
        return getAge() >= 18; }
    public boolean isSenior()  {
        return getAge() >= 65; }
    public boolean isBetweenAges(int min, int max) {
        int a = getAge(); return a >= min && a <= max; }

    @Override
    public String toString() {
        return getFullName() + " (DOB: " + dateOfBirth + ", Gender: " + gender + ")";
    }
}