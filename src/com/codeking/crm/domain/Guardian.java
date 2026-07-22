package com.codeking.crm.domain;

import java.time.LocalDate;

public class Guardian extends Person {
    private Relationship relationship;
    private ContactDetails contact;

    // Minimal ctor (no contact yet)
    public Guardian(String surname, String firstName, String middleName,
                    LocalDate dateOfBirth, Gender gender, Relationship relationship) {
        super(surname, firstName, middleName, dateOfBirth, gender);
        this.relationship = Person.required(relationship, "Relationship");
        requireAdult(); // guardians must be >= 18
    }

    // Convenience ctor with contact
    public Guardian(String surname, String firstName, String middleName,
                    LocalDate dateOfBirth, Gender gender,
                    ContactDetails contact, Relationship relationship) {
        super(surname, firstName, middleName, dateOfBirth, gender);
        this.contact = contact; // optional
        this.relationship = Person.required(relationship, "Relationship");
        requireAdult();
    }

    // Optional convenience ctor that accepts String gender and maps to enum
    public Guardian(String surname, String firstName, String middleName,
                    LocalDate dateOfBirth, String genderInput,
                    ContactDetails contact, Relationship relationship) {
        this(surname, firstName, middleName, dateOfBirth,
                Gender.fromInput(genderInput), contact, relationship);
    }

    // Getters / setters
    public ContactDetails getContact() { return contact;}
    public void setContact(ContactDetails contact)  {
        this.contact = contact; }

    public Relationship getRelationship() { return relationship; }
    public void setRelationship(Relationship rel)   {
        this.relationship = Person.required(rel, "Relationship"); }

    // Simple rule: guardian must be adult
    private void requireAdult() {
        if (!isAdult()) {
            throw new IllegalArgumentException("Guardian must be at least 18 years old.");
        }
    }

    @Override
    public String toString() {
        String base = super.toString() + " | Relationship: " + relationship;
        return (contact == null) ? base : base + " | Contact: " + contact;
    }
}

