# Java CRM

A Java-based Customer Relationship Management (CRM) application built while learning object-oriented programming, software design principles, and clean code practices.

The project focuses on building a maintainable domain model by separating business objects, validation logic, and user interaction into clearly defined components. Although the current implementation uses a console interface, the application is being designed to evolve into a larger CRM platform.

---

# Features

Current Version (v1.0.0)

- Console-based client registration
- Person abstraction using inheritance
- Client and Guardian domain models
- Contact details management
- Name validation and normalisation
- Date of birth validation
- Email validation
- Swiss phone number validation
- Required field validation
- Age validation and categorisation
- Interactive user input with validation and retry handling
- Separation of domain, validation and user interface logic

---

# Project Structure

```
src
│
├── domain
│   ├── contact
│   ├── finance
│   └── person
│
├── ui
│
└── validation
```

The project currently separates responsibilities into:

- **domain** — Business objects and enums.
- **validation** — Input and business validation.
- **ui** — Console user interface and user input handling.

---

# Technologies

- Java 21
- IntelliJ IDEA
- Object-Oriented Programming (OOP)

---

# Current Status

Version **1.0.0** establishes the core CRM domain model.

Implemented:

- Person hierarchy
- Contact details
- Validation framework
- Console registration workflow

Placeholders currently included:

- Address
- Invoice

These classes exist as part of the planned architecture but are not yet implemented.

---

# Roadmap

## Version 1.1

- Address implementation
- Improved console formatting
- Additional validation improvements

## Version 1.2

- Membership management
- Guardian registration workflow
- Improved client registration process

## Future Versions

- Invoice generation
- Data persistence
- Marketing and communication tools
- Reporting and datasets
- JavaFX desktop interface
- Spring Boot REST API
- Database integration

---

# Documentation

| Document | Purpose |
|-----------|---------|
| README.md | Project overview and roadmap |
| CHANGELOG.md | Version history |
| DEVELOPMENT_JOURNAL.md | Development decisions and progress |
| LESSONS_LEARNED.md | Engineering concepts learned |
| TROUBLESHOOTING.md | Problems encountered and solutions |
| ARCHITECTURE.md | Project structure and design decisions |

---

# Learning Objectives

This project is being developed to improve understanding of:

- Object-oriented programming
- Separation of concerns
- Encapsulation
- Validation strategies
- Domain modelling
- Refactoring
- Clean code
- Software architecture