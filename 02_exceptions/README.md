<div align="center">

<img src="assets/banner.svg" alt="S1.02 — Exceptions: Error Handling &amp; Validation" width="100%">

![Type](https://img.shields.io/badge/Type-Bootcamp-FACC15?style=for-the-badge&labelColor=111111)
![Stack](https://img.shields.io/badge/Stack-Java-FACC15?style=for-the-badge&labelColor=111111)

</div>

<img src="assets/divider.svg" alt="" width="100%">

## Overview

This module explores exception handling in Java through practical exercises. It focuses on standard and custom exceptions, input validation, and the separation of responsibilities to build resilient console applications.

<img src="assets/divider.svg" alt="" width="100%">

## Exercises

### Level 1 — Custom Exceptions and Error Handling

- **Sales Management:** Model products and sales, calculate totals, and use `EmptySaleException` to prevent calculations on empty sales.
- Handle `IndexOutOfBoundsException` and explore the difference between checked and unchecked exceptions.

---

### Level 2 — Safe Console Input

- **ConsoleReader:** Build reusable static methods for reading numeric values, characters, strings, and yes/no responses using a single `Scanner`.
- Handle `InputMismatchException` and custom validation exceptions, prompting the user again until valid input is provided.

---

### Level 3 — Cinema Seat Reservations

- Build an interactive console application to reserve, cancel, and display seats and filter reservations by person.
- Separate application initialization, console interaction, business logic, and the seat model using `InstanceMain`, `ConsoleUI`, `ReservationService`, and `Seat`.
- Use custom unchecked exceptions to handle invalid seat positions, invalid names, and reservation conflicts. Implement `equals()`, `hashCode()`, and `toString()` for seat objects.

<img src="assets/divider.svg" alt="" width="100%">

## Learning Objectives

- Throw and catch standard and custom exceptions.
- Distinguish between checked and unchecked exceptions.
- Validate user input and recover from invalid values.
- Design reusable input methods and separate application responsibilities.
- Manage object collections and enforce domain-specific validation rules.
