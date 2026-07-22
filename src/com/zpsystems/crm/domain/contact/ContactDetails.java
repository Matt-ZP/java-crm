package com.zpsystems.crm.domain.contact;

import com.zpsystems.crm.validation.ContactDetailsValidator;

public class ContactDetails {
    private String email;
    private String phone;

    // Constructor
    public ContactDetails(String email, String phone) {
        this.email = ContactDetailsValidator.validateEmail(email);
        this.phone = ContactDetailsValidator.validatePhone(phone);
    }

    // Getters and setters
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = ContactDetailsValidator.validateEmail(email);
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = ContactDetailsValidator.validatePhone(phone);
    }

    @Override
    public String toString() {
        return "Email: "
                + email
                + ", Phone: "
                + phone;
    }
}