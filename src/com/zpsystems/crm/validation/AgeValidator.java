package com.zpsystems.crm.validation;

import com.zpsystems.crm.domain.person.Client;

public class AgeValidator {

    private AgeValidator() {
    }

    public static void validate(Client client) {

        if (client.isBetweenAges(14, 17)) {
            throw new IllegalArgumentException(
                    "Minors between 14 and 17 years old require a legal guardian."
            );
        }

        if (client.isMinor()) {
            throw new IllegalArgumentException(
                    "Clients under 14 cannot register."
            );
        }
    }
}

