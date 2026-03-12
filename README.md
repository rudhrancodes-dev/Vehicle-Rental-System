To help you post this Vehicle Rental System to GitHub, here is a professional README.md that highlights your Java skills and the project's architecture.

Vehicle Rental System (Java)
A console-based application designed to manage vehicle inventory and streamline the rental process for customers. This project demonstrates core Object-Oriented Programming (OOP) principles, efficient state management, and the use of Java's utility libraries.

## Project Overview
The Vehicle Rental System provides a dual-interface environment where an administrator manages the fleet and customers can browse and rent vehicles. The system ensures data integrity by tracking vehicle availability in real-time and generating unique transaction records.

## Key Features
Dual-User Roles: Separate logic flows for Admin and Customer panels.

Inventory Management: Full CRUD-like capabilities for adding, viewing, and updating vehicle status.

Automated Rental Logic: Calculates total costs based on daily rates and duration.

Unique Transaction Tracking: Utilizes java.util.UUID to generate distinct rental IDs for every transaction.

Availability Guardrails: Prevents double-booking by automatically toggling vehicle status upon rental.

## Technical Architecture
The project is built with a focus on Separation of Concerns, utilizing specific manager classes to handle business logic:

Vehicle Class: Defines the data structure for vehicle entities (ID, Brand, Model, Rent, etc.).

VehicleManager: Handles the storage and retrieval of the vehicle fleet.

RentalManager: Manages the creation and tracking of rental agreements.

Main Class: Orchestrates the user interface and input handling via Scanner.

## Tech Stack
Language: Java 8+

Libraries:

java.util.Scanner: For user input processing.

java.util.UUID: For unique ID generation.

java.util.List & ArrayList: For in-memory data storage.

## Getting Started
Prerequisites
Java Development Kit (JDK) installed on your machine.

A terminal or IDE (IntelliJ, Eclipse, or VS Code).

Installation & Execution
Clone the repository:

Bash
git clone https://github.com/rudhrancodes-dev/Vehicle_Rental_System.git
Compile the program:

Bash
javac Main.java
Run the application:

Bash
java Main
