# Architecture

---

# Architecture Goals

The current architecture is designed to:

- keep the application easy to understand and maintain
- separate user interface from business logic
- separate validation from the domain model
- apply the Single Responsibility Principle (SRP)
- minimise duplicated code through reusable validation components
- support future expansion without major restructuring

---

# Project Overview

The Java CRM project follows a layered structure that separates business objects, validation logic and user interaction into independent packages.

The objective is to keep each class focused on a single responsibility, making the application easier to understand, maintain and extend.

---

# Package Structure

```
src
└── com
    └── zpsystems
        └── crm
            ├── domain
            │   ├── contact
            │   ├── finance
            │   └── person
            │
            ├── ui
            │
            └── validation
```

---

# Package Responsibilities

## domain

Contains the business objects that represent the CRM domain.

Current packages include:

- **person**
    - Person
    - Client
    - Guardian
    - Gender
    - Relationship
    - AgeCategory

- **contact**
    - ContactDetails
    - Address *(placeholder)*
    - ContactType
    - AddressType

- **finance**
    - Invoice *(placeholder)*

---

## validation

Contains reusable validation classes.

Current validators:

- NameValidator
- DateOfBirthValidator
- ContactDetailsValidator
- RequiredFieldValidator
- AgeValidator

Validation is intentionally separated from the domain model to improve maintainability and reduce duplicated code.

---

## ui

Contains the console application.

Current classes:

- CRMConsoleApp
- InputReader

Responsibilities are divided as follows:

- **CRMConsoleApp** coordinates the application.
- **InputReader** manages all user interaction and input validation loops.

---

# Design Principles

The project currently applies the following software engineering principles:

- Separation of Concerns
- Single Responsibility Principle (SRP)
- Encapsulation
- Reusable validation components
- Strong typing through enums
- Clear package organisation

---

# Current Architecture

```
                User
                  │
                  ▼
           CRMConsoleApp
                  │
                  ▼
             InputReader
                  │
                  ▼
          Validation Classes
                  │
                  ▼
            Domain Objects
```

Each layer has a clearly defined responsibility.

---

# Future Expansion

The architecture is designed to support future enhancements without major restructuring.

Planned additions include:

- Address implementation
- Membership management
- Invoice generation
- Database persistence
- JavaFX desktop interface
- Spring Boot REST API