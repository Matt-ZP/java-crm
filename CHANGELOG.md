# Changelog

All notable changes to this project will be documented in this file.

This project follows **Semantic Versioning** (`MAJOR.MINOR.PATCH`).

---

## [Unreleased]

No unreleased changes.

# Version 1.0.0

Initial public release.

## Added

- Console-based client registration.
- Person, Client and Guardian domain model.
- ContactDetails value object.
- Gender, Relationship and AgeCategory enums.
- Interactive console input with retry handling.
- Swiss phone number validation.
- Email validation.
- Date of birth validation.
- Name validation and normalisation.

## Changed

- Refactored validation logic into dedicated validator classes.
- Extracted console input logic into `InputReader`.
- Simplified `CRMConsoleApp` so it coordinates application flow only.
- Improved separation between UI, domain and validation packages.
- Replaced string-based age categories with the `AgeCategory` enum.
- Improved project package structure.

## Versioning Guide

| Version | Meaning | Example |
|----------|---------|---------|
| **MAJOR** | Breaking changes or significant redesign | `2.0.0` |
| **MINOR** | New features that remain backwards compatible | `1.1.0` |
| **PATCH** | Bug fixes, documentation updates, or small improvements | `1.1.1` |
