# Vehicle Rental System

A console-based Java application for managing vehicle inventory and handling rental operations through separate admin and customer workflows.

This project demonstrates object-oriented design, file-based persistence, and simple business workflow management in a command-line environment.

## Overview

The system is built around two primary usage flows:

- **Admin operations** for adding vehicles, viewing inventory, and updating availability
- **Customer operations** for renting vehicles and starting the return workflow

Vehicle and rental records are persisted to local text files, making the project a straightforward example of Java application structure without relying on external databases or frameworks.

## Key Features

- Separate admin and customer menu flows
- Vehicle inventory management
- Availability tracking for rental guardrails
- Rental creation with generated unique IDs
- File-based storage for vehicles and rentals
- Console-driven interaction using `Scanner`

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java |
| Runtime Style | Console application |
| Persistence | Text-file storage |
| Core Utilities | `Scanner`, `UUID`, collections, file I/O |

## Project Structure

```text
Vehicle-Rental-System/
├── VRS/
│   ├── Main.java             # Entry point and menu handling
│   ├── Vehicle.java          # Vehicle entity
│   ├── Customer.java         # Customer model
│   ├── Rental.java           # Rental entity
│   ├── VehicleManager.java   # Vehicle persistence and updates
│   ├── RentalManager.java    # Rental persistence
│   └── data/
│       ├── vehicles.txt      # Vehicle records
│       └── rentals.txt       # Rental records
└── README.md
```

## How It Works

### Admin Flow

The admin flow currently supports:

- adding a vehicle
- viewing all vehicles
- updating vehicle availability

### Customer Flow

The customer flow currently supports:

- renting an available vehicle
- creating a rental record with a generated UUID
- marking the rented vehicle as unavailable

The return flow is started in the menu structure but is not fully implemented yet.

## Data Handling

This project stores data in flat files:

- `data/vehicles.txt`
- `data/rentals.txt`

Each manager class reads and writes those files to persist state between runs.

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/rudhrancodes-dev/Vehicle-Rental-System.git
cd Vehicle-Rental-System/VRS
```

### 2. Compile the project

```bash
javac *.java
```

### 3. Run the application

```bash
java Main
```

## Learning Value

This project is useful for practicing:

- Java class design
- basic separation of concerns
- console-based user interaction
- file handling and record persistence
- simple business-logic workflows

## Possible Improvements

To take the project further, the next strong upgrades would be:

- completing the vehicle return workflow
- validating user input more safely
- separating UI and business logic more clearly
- replacing text files with a database-backed storage layer
- adding authentication for admin actions

## Repository Purpose

This repository serves as a practical Java learning project and a clean example of a small management system built with core language features and no external frameworks.

## Author

Built by [Rudhran B](https://github.com/rudhrancodes-dev)
