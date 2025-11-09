# Parking Lot Management System

A comprehensive Java-based parking lot management system with automated ticketing functionality, developed using Maven and tested with JUnit 5.

## 🚗 Overview

This system provides an automated solution for managing multi-storey parking lots with features including:

- **Automated Ticketing**: Issues tickets with unique IDs when cars enter
- **Smart Slot Allocation**: Assigns nearest available slot to entry point
- **Government Compliance**: Provides search functionality for regulatory requirements
- **Comprehensive Testing**: 53+ unit tests ensuring reliability


## 🚀 Getting Started

### Prerequisites

- **Java 11+** (Tested with Java 21)
- **Maven 3.6+** for build management

### Building the Project

# Clean and compile the project
mvn clean compile

# Run all tests
mvn test

# Package the application
mvn package

## 💻 Usage

### Running the Console Application

```bash
# Compile and run the main application
mvn exec:java -Dexec.mainClass="com.parkinglot.ParkingLotApplication"
```

### Interactive Menu

The application provides an interactive console menu:

1. **Park a car** - Enter registration number and color
2. **Exit a car** - Use ticket ID to remove car
3. **Find cars by color** - Search by car color
4. **Find slot by registration** - Locate car by registration number
5. **Find slots by color** - Find all slots with cars of specific color
6. **Show parking status** - View current occupancy
7. **Exit** - Close application


## 🔧 Core Features

### 1. Automated Ticketing System
- **Unique Ticket IDs**: Auto-generated with format `TICKET_XXXXXX`
- **Timestamp Tracking**: Records issue time for each ticket
- **Validation**: Prevents duplicate parking and invalid exits

### 2. Smart Slot Management
- **Nearest Slot Allocation**: Always assigns slot closest to entry (lowest number)
- **Real-time Availability**: Tracks occupied/available slots
- **Efficient Reallocation**: Freed slots immediately available for new cars

### 3. Government Regulation Compliance
- **Search by Color**: Find all registration numbers of cars with specific color
- **Locate by Registration**: Find exact slot number for any registration
- **Color-based Slot Search**: List all slots containing cars of specific color
- **Case-insensitive Searches**: Handles various input formats

### 4. Robust Error Handling
- **Capacity Management**: Prevents parking when lot is full
- **Duplicate Prevention**: Blocks same registration number parking twice
- **Input Validation**: Comprehensive validation for all inputs
- **Graceful Failures**: Meaningful error messages for all edge cases

## 🧪 Testing

### Running Tests

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=ParkingLotServiceTest

# Run tests with verbose output
mvn test -Dtest=ParkingLotServiceTest -Dmaven.surefire.debug=true
```










