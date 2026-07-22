package com.zpsystems.crm.domain.person;

import java.time.LocalDate;
import java.time.Period;

import com.zpsystems.crm.validation.NameValidator;
import com.zpsystems.crm.validation.DateOfBirthValidator;
import com.zpsystems.crm.validation.RequiredFieldValidator;

public abstract class Person {
    private String surname;
    private String firstName;
    private String middleName; // optional
    private LocalDate dateOfBirth;
    private Gender gender;

    // Constructor
    public Person(
            String surname,
            String firstName,
            String middleName,
            LocalDate dateOfBirth,
            Gender gender
    ) {
        this.surname = NameValidator.validateAndNormalise(surname, "Surname");
        this.firstName = NameValidator.validateAndNormalise(firstName, "First name");
        this.middleName = validateOptionalMiddleName(middleName);
        this.dateOfBirth = DateOfBirthValidator.validate(dateOfBirth);
        this.gender = RequiredFieldValidator.validate(gender, "Gender");
    }

    // Getters and setters
    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = NameValidator.validateAndNormalise(surname, "Surname");
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = NameValidator.validateAndNormalise(firstName, "First name");
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = validateOptionalMiddleName(middleName);
    }

    public String getFullName() {
        if (middleName == null) {
            return firstName + " " + surname;
        }

        return firstName + " " + middleName + " " + surname;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = DateOfBirthValidator.validate(dateOfBirth);
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = RequiredFieldValidator.validate(gender, "Gender");
    }

    public int getAge() {
        return Period.between(dateOfBirth, LocalDate.now()).getYears();
    }

    /**
     * Returns the total number of complete months since birth.
     */
    public int getAgeInMonths() {
        Period period = Period.between(dateOfBirth, LocalDate.now());
        return period.getYears() * 12 + period.getMonths();
    }

    public AgeCategory getAgeCategory() {
        int age = getAge();

        if (age == 0) {return AgeCategory.INFANT;}
        if (age < 18) {return AgeCategory.MINOR;}
        if (age < 65) {return AgeCategory.ADULT;}

        return AgeCategory.SENIOR;
    }

    public boolean isMinor() {
        return getAgeCategory() == AgeCategory.MINOR;
    }

    public boolean isAdult() {
        return getAgeCategory() == AgeCategory.ADULT;
    }

    public boolean isSenior() {
        return getAgeCategory() == AgeCategory.SENIOR;
    }

    public boolean isBetweenAges(int min, int max) {
        int age = getAge();

        return age >= min && age <= max;
    }

    // Helper methods
    private static String validateOptionalMiddleName(String middleName) {
        if (middleName == null || middleName.isBlank()) {
            return null;
        }

        return NameValidator.validateAndNormalise(middleName, "Middle name");
    }

    @Override
    public String toString() {
        return getFullName()
                + " (DOB: "
                + dateOfBirth
                + ", Gender: "
                + gender
                + ")";
    }
}