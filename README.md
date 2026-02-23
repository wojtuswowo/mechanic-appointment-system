# Car Service Calendar – Java Desktop Application

## Overview

Car Service Calendar is a Java desktop application designed to manage customers, their vehicles, and service appointments in a structured and user-friendly way.

The application follows the MVC (Model–View–Controller) architecture and includes comprehensive unit testing for the model layer.

It allows managing:

* Customers
* Vehicles assigned to customers
* Service appointments
* Appointment summaries

The project demonstrates clean object-oriented design, validation logic, exception handling, stream processing, editable table models, and unit testing with JUnit 5.

## Preview

![Main Menu](assets/main-menu.png)

![Error Message](assets/error-message.png)

---

## Architecture

The application is divided into three main layers:

### Model

Contains the business logic and domain classes:

* Calendar
* Customer
* Vehicle
* Appointment
* AppointmentSummary
* Custom exceptions (e.g., DuplicateCustomerIdException, DuplicateVehicleNumberPlateException)

**Responsibilities:**

* Data validation
* Business rules enforcement
* Preventing duplicates
* Safe deletion logic (e.g., preventing removal of customers with assigned vehicles)
* Building appointment summaries

---

### View

Built using Java Swing.

**Features:**

* Editable JTable for customers
* Dynamic refresh of appointment summaries
* Event-driven UI updates
* Custom TableModel implementations

---

### Controller

Responsible for:

* Communication between View and Model
* Handling user actions (button clicks, table edits)
* Data refresh operations

---

## Features

### Customer Management

* Add one or multiple customers (varargs support)
* Prevent duplicate customer IDs
* Edit customer data directly inside table cells
* Delete customer (only if no vehicles are assigned)

### Vehicle Management

* Add vehicles linked to customers
* Prevent duplicate number plates
* Retrieve vehicles by number plate
* Delete vehicles (only if no appointments exist)

### Appointment Management

* Add appointments for vehicles
* Delete appointments
* Generate structured appointment summaries

---

## Appointment Summary

The `AppointmentSummary` record aggregates:

* Vehicle number plate
* Brand
* Model
* Owner full name
* Date
* Title
* Description

It is used for displaying structured summary tables in the user interface.

---

## Testing

The project includes comprehensive JUnit 5 unit tests for all public methods in the model layer (excluding constructors, getters, and setters).

### Test Coverage Includes:

* Correct data scenarios
* Duplicate ID handling
* Duplicate number plate handling
* Null input handling
* Invalid data (empty strings, whitespace, incorrect values)
* Deletion of linked entities (e.g., deleting vehicle with appointments)
* Varargs method testing
* Parameterized tests (`@ParameterizedTest`, `@NullSource`, `@ValueSource`, `@MethodSource`)

The test suite ensures correct behavior for both valid and invalid inputs.

---

## Javadoc

The project includes full API documentation generated using Javadoc.

All public classes and methods in the model, view, and controller layers are documented with descriptions of their responsibilities, parameters, and behavior.

To generate the documentation using Maven:

```
mvn javadoc:javadoc
```

After generation, the documentation can be found in:

```
target/site/apidocs/index.html
```

The Javadoc provides a structured overview of the system architecture and serves as formal technical documentation of the codebase.

---

## Technologies Used

* Java
* Java Swing (GUI)
* JUnit 5
* Streams API and Lambda Expressions
* MVC Architecture
* Maven

---

## Design Highlights

* Use of Java Records (`AppointmentSummary`)
* Defensive programming
* Business rule validation
* Stream-based data processing
* Editable JTable implementation
* Clear separation of concerns (MVC)
* Parameterized and edge-case-focused unit testing
* Complete API documentation using Javadoc

---

## Possible Future Improvements

* Data persistence (e.g., file or database storage)
* Improved validation layer
* Search and filtering functionality
* Exporting summaries (CSV/PDF)
* Migration to a modern UI framework (e.g., JavaFX)
