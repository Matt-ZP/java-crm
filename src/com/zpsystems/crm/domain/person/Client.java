package com.zpsystems.crm.domain.person;

import com.zpsystems.crm.domain.contact.ContactDetails;

import java.time.LocalDate;

public class Client extends Person {
    private ContactDetails contact;

    // Primary constructor (enum Gender)
    public Client(String surname, String firstName, String middleName,
                  LocalDate dateOfBirth, Gender gender) {
        super(surname, firstName, middleName, dateOfBirth, gender);
    }

    // Convenience constructor (enum Gender + contact)
    public Client(String surname, String firstName, String middleName,
                  LocalDate dateOfBirth, Gender gender, ContactDetails contact) {
        super(surname, firstName, middleName, dateOfBirth, gender);
        this.contact = contact;
    }

    // Convenience constructor that accepts String gender and converts to enum
    public Client(String surname, String firstName, String middleName,
                  LocalDate dateOfBirth, String genderInput, ContactDetails contact) {
        this(surname, firstName, middleName, dateOfBirth, Gender.fromInput(genderInput), contact);
    }

    // Getters and setters
    public ContactDetails getContact() { return contact; }
    public void setContact(ContactDetails contact) { this.contact = contact; }

    @Override
    public String toString() {
        String base = super.toString();
        return (contact == null) ? base : base + " | Contact: " + contact;
    }
}