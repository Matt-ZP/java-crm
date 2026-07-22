package com.zpsystems.crm.domain.person;

public enum AgeCategory {

    INFANT("Infant"),
    MINOR("Under 18 / Minor"),
    ADULT("Adult"),
    SENIOR("Senior (65+)");

    private final String displayName;

    AgeCategory(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}