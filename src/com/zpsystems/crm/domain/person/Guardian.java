package com.zpsystems.crm.domain.person;

import com.zpsystems.crm.domain.contact.ContactDetails;
import com.zpsystems.crm.validation.RequiredFieldValidator;

import java.time.LocalDate;

public class Guardian extends Person {
    private Relationship relationship;
    private ContactDetails contact; // optional

    // Constructor without contact details
    public Guardian(
            String surname,
            String firstName,
            String middleName,
            LocalDate dateOfBirth,
            Gender gender,
            Relationship relationship
    ) {
        this(
                surname,
                firstName,
                middleName,
                dateOfBirth,
                gender,
                null,
                relationship
        );
    }

    // Main constructor
    public Guardian(
            String surname,
            String firstName,
            String middleName,
            LocalDate dateOfBirth,
            Gender gender,
            ContactDetails contact,
            Relationship relationship
    ) {
        super(
                surname,
                firstName,
                middleName,
                dateOfBirth,
                gender
        );

        this.contact = contact;

        this.relationship = RequiredFieldValidator.validate(relationship, "Relationship");
        requireAdult();
    }

    // Constructor accepting gender as text
    public Guardian(
            String surname,
            String firstName,
            String middleName,
            LocalDate dateOfBirth,
            String genderInput,
            ContactDetails contact,
            Relationship relationship
    ) {
        this(
                surname,
                firstName,
                middleName,
                dateOfBirth,
                Gender.fromInput(genderInput),
                contact,
                relationship
        );
    }

    public ContactDetails getContact() {
        return contact;
    }

    public void setContact(ContactDetails contact) {
        this.contact = contact;
    }

    public Relationship getRelationship() {
        return relationship;
    }

    public void setRelationship(Relationship relationship) {
        this.relationship = RequiredFieldValidator.validate(relationship, "Relationship");
    }

    private void requireAdult() {
        if (!isAdult()) {
            throw new IllegalArgumentException("Guardian must be at least 18 years old.");
        }
    }

    @Override
    public String toString() {
        String result = super.toString()
                + " | Relationship: "
                + relationship;

        if (contact != null) {
            result += " | Contact: " + contact;
        }

        return result;
    }
}
