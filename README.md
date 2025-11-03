# Parking Lot Management System

A comprehensive Java-based parking lot management system with automated ticketing functionality, developed using Maven and tested with JUnit 5.

## 🚗 Overview

This system provides an automated solution for managing multi-storey parking lots with features including:

- **Automated Ticketing**: Issues tickets with unique IDs when cars enter
- **Smart Slot Allocation**: Assigns nearest available slot to entry point
- **Government Compliance**: Provides search functionality for regulatory requirements
- **Comprehensive Testing**: 53+ unit tests ensuring reliability

## 🏗️ Project Structure

```
PL/
├── pom.xml                                    # Maven configuration
├── README.md                                  # This file
├── .github/
│   └── copilot-instructions.md               # GitHub Copilot instructions
└── src/
    ├── main/java/com/parkinglot/
    │   ├── ParkingLotApplication.java         # Main console application
    │   ├── model/                             # Domain models
    │   │   ├── Car.java                       # Car entity
    │   │   ├── ParkingSlot.java               # Parking slot entity
    │   │   └── Ticket.java                    # Ticket entity
    │   └── service/
    │       └── ParkingLotService.java         # Core business logic
    └── test/java/com/parkinglot/              # Unit tests
        ├── model/
        │   ├── CarTest.java
        │   ├── ParkingSlotTest.java
        │   └── TicketTest.java
        └── service/
            └── ParkingLotServiceTest.java
```

## 🚀 Getting Started

### Prerequisites

- **Java 11+** (Tested with Java 21)
- **Maven 3.6+** for build management

### Building the Project

```bash
# Clone or navigate to the project directory
cd PL

# Clean and compile the project
mvn clean compile

# Run all tests
mvn test

# Package the application
mvn package
```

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

### Programming API

```java
// Create a parking lot with 10 slots
ParkingLotService parkingLot = new ParkingLotService(10);

// Park a car
Car car = new Car("ABC-123", "Red");
Ticket ticket = parkingLot.parkCar(car);
System.out.println("Parked in slot: " + ticket.getSlotNumber());

// Government regulation queries
List<String> redCars = parkingLot.getRegistrationNumbersByColor("Red");
int slot = parkingLot.getSlotByRegistrationNumber("ABC-123");
List<Integer> redCarSlots = parkingLot.getSlotsByColor("Red");

// Exit car
Car exitedCar = parkingLot.exitCar(ticket.getTicketId());
```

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

### Test Coverage
- **53 Unit Tests** covering all functionality
- **100% Method Coverage** for core business logic
- **Edge Cases**: Comprehensive testing of error conditions
- **Parameterized Tests**: Multiple input validation scenarios

### Running Tests

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=ParkingLotServiceTest

# Run tests with verbose output
mvn test -Dtest=ParkingLotServiceTest -Dmaven.surefire.debug=true
```

### Test Categories

1. **Model Tests**: Validate entity behavior and constraints
2. **Service Tests**: Test core business logic and edge cases
3. **Integration Scenarios**: End-to-end parking workflows
4. **Error Handling**: Exception scenarios and validation

## 📋 API Reference

### ParkingLotService

#### Constructor
- `ParkingLotService(int capacity)` - Creates parking lot with specified capacity

#### Core Operations
- `Ticket parkCar(Car car)` - Parks car and returns ticket
- `Car exitCar(String ticketId)` - Removes car using ticket ID

#### Government Regulation Features
- `List<String> getRegistrationNumbersByColor(String color)` - Find cars by color
- `int getSlotByRegistrationNumber(String registrationNumber)` - Find slot by registration
- `List<Integer> getSlotsByColor(String color)` - Find slots by car color

#### Status Methods
- `Map<Integer, Car> getParkingLotStatus()` - Current occupancy status
- `int getAvailableSlots()` - Number of free slots
- `boolean isFull()` - Check if parking lot is full
- `boolean isEmpty()` - Check if parking lot is empty

### Model Classes

#### Car
```java
Car car = new Car("ABC-123", "Red");
String registration = car.getRegistrationNumber();
String color = car.getColor();
```

#### Ticket
```java
String ticketId = ticket.getTicketId();
int slotNumber = ticket.getSlotNumber();
Car parkedCar = ticket.getCar();
LocalDateTime issueTime = ticket.getIssueTime();
```

## 🛠️ Development

### Code Style
- **Java Naming Conventions**: CamelCase for methods, PascalCase for classes
- **Javadoc Documentation**: All public APIs documented
- **Clean Code Principles**: Single responsibility, clear method names
- **Defensive Programming**: Comprehensive input validation

### Design Patterns Used
- **Builder Pattern**: For complex object construction
- **Service Layer Pattern**: Separation of business logic
- **Value Objects**: Immutable domain entities
- **Dependency Injection Ready**: Loose coupling between components

### Adding New Features

1. **Model Changes**: Update entity classes in `model/` package
2. **Business Logic**: Modify `ParkingLotService` class
3. **Tests First**: Write tests before implementation
4. **Documentation**: Update README and Javadoc

## 🔍 Troubleshooting

### Common Issues

**Maven Not Found**
```bash
# Check Maven installation
mvn --version

# If not found, install via Homebrew (macOS)
brew install maven
```

**Compilation Errors**
```bash
# Clean and recompile
mvn clean compile

# Check Java version compatibility
java --version
```

**Test Failures**
```bash
# Run tests with detailed output
mvn test -X

# Run specific failing test
mvn test -Dtest=FailingTestClass#testMethod
```

## 🤝 Contributing

1. **Fork** the repository
2. **Create** feature branch (`git checkout -b feature/AmazingFeature`)
3. **Add tests** for new functionality
4. **Ensure** all tests pass (`mvn test`)
5. **Commit** changes (`git commit -m 'Add AmazingFeature'`)
6. **Push** to branch (`git push origin feature/AmazingFeature`)
7. **Open** Pull Request

## 📝 License

This project is developed for educational and demonstration purposes.

## 📧 Support

For questions or issues:
1. Check existing test cases for usage examples
2. Review Javadoc documentation in source files
3. Examine console application for interactive examples

---

**Built with ❤️ using Java, Maven, and JUnit 5**
