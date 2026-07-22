# Issues

## Issue #1: Validation Logic Coupled to Domain Model

    Date: 2026-07-22

---

## Problem

Validation logic was implemented directly inside the `Person` and `ContactDetails` classes.

As additional validation rules were introduced, the domain classes became responsible for both representing business objects and validating user input.

---

## Symptoms

- Large domain classes.
- Mixed business and validation logic.
- Reduced maintainability.
- Validation code duplicated across the application.

---

## Cause

Validation responsibilities were placed inside the domain model during the initial implementation.

---

## Solution

Created dedicated validator classes:

- `NameValidator`
- `DateOfBirthValidator`
- `ContactDetailsValidator`
- `RequiredFieldValidator`
- `AgeValidator`

The domain classes now delegate validation instead of implementing it directly.

---

## Verification

- Validation continues to function correctly.
- Domain classes are significantly smaller.
- Validation logic is reusable throughout the application.

---

## Prevention

Keep domain classes focused on representing business objects.

Place reusable validation logic into dedicated validator classes.

---

## Issue #2: CRMConsoleApp Becoming Too Large

    Date: 2026-07-22

---

## Problem

`CRMConsoleApp` became responsible for both controlling the application flow and collecting user input.

---

## Symptoms

- Long class.
- Multiple responsibilities.
- Difficult to maintain as additional validation was added.

---

## Cause

Console input methods were implemented directly inside the main application class.

---

## Solution

Extracted all console input methods into a dedicated `InputReader` class.

---

## Verification

- `CRMConsoleApp` now focuses on coordinating the application.
- User interaction is isolated within `InputReader`.

---

## Prevention

Separate application flow from user interaction whenever the responsibilities begin to diverge.

---

## Issue #3: Age Categories Represented as Strings

    Date: 2026-07-22

---

## Problem

Age categories were represented using `String` values.

---

## Symptoms

- String comparisons throughout the application.
- Increased risk of typographical errors.
- Business rules were not strongly typed.

---

## Cause

Strings were initially used as a simple implementation during early development.

---

## Solution

Replaced string values with the `AgeCategory` enum.

---

## Verification

Age categorisation now uses enum values throughout the application.

---

## Prevention

Prefer enums over strings when representing fixed sets of business values.

- [README](../README.md)
- [CHANGELOG](../CHANGELOG.md)
- [DEVELOPMENT_JOURNAL](DEVELOPMENT_JOURNAL.md)
- [LESSONS_LEARNED](LESSONS_LEARNED.md)