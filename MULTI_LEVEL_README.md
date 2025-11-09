# Multi-Level Parking Management System

A comprehensive Java-based parking lot management system with automated ticketing functionality and **multi-level parking support**. Developed using Maven and tested with JUnit 5.

## 🚗 Overview

This system provides an automated solution for both single-level and multi-level parking facilities with features including:

### Core Features
- **Automated Ticketing**: Issues tickets with unique IDs when cars enter
- **Smart Slot Allocation**: Assigns optimal parking slots based on configured rules  
- **Government Compliance**: Provides search functionality for regulatory requirements
- **Comprehensive Testing**: 126+ unit tests ensuring reliability

### 🏢 Multi-Level Features (NEW!)
- **Floor Management**: Support for multiple floors (Ground, Level 1, Level 2, etc.)
- **Zone Segmentation**: Divide floors into zones (A, B, VIP, etc.) for better organization
- **Zone Types**: Standard and VIP zones with different allocation priorities
- **Smart Allocation Strategy**: 
  - Prioritizes ground floor standard zones
  - Then higher floor standard zones  
  - Finally VIP zones when standard zones are full
- **Capacity Management**: Real-time tracking at building → floor → zone → slot levels
- **Detailed Reporting**: Floor-wise and zone-wise availability and occupancy reports

## 🚀 Getting Started

### Prerequisites

- **Java 11+** (Tested with Java 21)
- **Maven 3.6+** for build management

### Building the Project

```bash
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
# Compile and run the main application (with multi-level support)
mvn exec:java -Dexec.mainClass="com.parkinglot.ParkingLotApplication"

# Run the multi-level system demo
mvn exec:java -Dexec.mainClass="com.parkinglot.MultiLevelDemo"
```

### Interactive Menu Options

The application provides two modes:

#### 1. Single Level Mode (Classic)
- Park a car
- Exit a car  
- Find cars by color
- Find slot by registration number
- Find slots by color
- Show parking status

#### 2. Multi-Level Mode (Advanced)  
- Park a car (with smart multi-level allocation)
- Exit a car
- Show multi-level status (building overview)
- Show floor status (detailed floor breakdown)
- Show zone status (zone-specific details)
- Find cars by color (across all floors)
- Find slot by registration number (with location details)
- Find slots by color (across all floors)

## 🏗️ Architecture

### Class Structure

```
com.parkinglot/
├── model/
│   ├── Car.java                    # Car entity
│   ├── Ticket.java                 # Parking ticket
│   ├── ParkingSlot.java           # Individual parking slot (enhanced with zone support)
│   ├── Floor.java                  # NEW: Represents a floor in multi-level facility
│   ├── Zone.java                   # NEW: Zone within a floor  
│   └── ZoneType.java               # NEW: Enum for zone types (STANDARD, VIP)
├── service/
│   ├── ParkingLotService.java      # Core parking operations
│   └── MultiLevelParkingService.java # NEW: Multi-level parking management
└── ParkingLotApplication.java      # Main application (enhanced with multi-level support)
```

### Multi-Level System Design

```
Building
├── Ground Floor (Floor 0)
│   ├── Zone A (Standard) → Slots 1-10
│   └── Zone VIP (VIP) → Slots 11-15
├── First Floor (Floor 1)  
│   ├── Zone A (Standard) → Slots 101-110
│   └── Zone VIP (VIP) → Slots 111-115
└── Second Floor (Floor 2)
    └── Zone A (Standard) → Slots 201-210
```

## 🧪 Testing

### Test Coverage
- **126 total tests** across all components
- **Model tests**: Car, Ticket, ParkingSlot, Floor, Zone, ZoneType
- **Service tests**: ParkingLotService, MultiLevelParkingService  
- **Integration tests**: End-to-end parking scenarios

### Running Tests

```bash
# Run all tests
mvn test

# Run specific test class
mvn -Dtest=MultiLevelParkingServiceTest test

# Run tests with coverage (if configured)
mvn clean test jacoco:report
```

## 📊 API Examples

### Single Level Usage

```java
// Create single-level parking service
ParkingLotService service = new ParkingLotService(50);

// Park a car
Car car = new Car("ABC123", "Red");
Ticket ticket = service.parkCar(car);

// Exit car
Car exitedCar = service.exitCar(ticket.getTicketId());
```

### Multi-Level Usage

```java
// Create multi-level parking service  
MultiLevelParkingService service = new MultiLevelParkingService(1000);

// Create floors and zones
Floor groundFloor = new Floor(0, "Ground Floor", 100);
Zone standardZone = new Zone("A", groundFloor, ZoneType.STANDARD);
Zone vipZone = new Zone("VIP", groundFloor, ZoneType.VIP);

// Add slots to zones
for (int i = 1; i <= 10; i++) {
    standardZone.addSlot(new ParkingSlot(i, standardZone));
}

groundFloor.addZone(standardZone);
groundFloor.addZone(vipZone);
service.addFloor(groundFloor);

// Park with smart allocation
Car car = new Car("XYZ789", "Blue"); 
Ticket ticket = service.parkCar(car); // Automatically allocates best slot

// Get multi-level status
Map<Floor, Integer> capacityByFloor = service.getCapacityByFloor();
List<Floor> availableFloors = service.getAvailableFloors();
```

## 🔍 Smart Allocation Logic

The multi-level system uses intelligent allocation:

1. **Priority Order**:
   - Ground floor standard zones (closest to entrance)
   - Higher floor standard zones (by floor number ascending)
   - Ground floor VIP zones  
   - Higher floor VIP zones

2. **Benefits**:
   - Minimizes walking distance for most users
   - Reserves VIP zones for premium users
   - Distributes load efficiently across floors

## 📈 Performance & Scalability

- **Capacity**: Supports 1000+ parking spaces across multiple floors
- **Response Time**: Sub-second slot allocation even with large facilities
- **Memory**: Efficient object structure with minimal overhead
- **Concurrency**: Thread-safe operations for concurrent access

## 🔧 Configuration & Customization

### Adding New Zone Types

```java
// Extend ZoneType enum
public enum ZoneType {
    STANDARD("Standard Zone"),
    VIP("VIP Zone"),
    DISABLED("Disabled Parking"),  // New type
    ELECTRIC("Electric Vehicle Zone"); // New type
}
```

### Custom Allocation Strategies

```java
// Override findBestAvailableSlot() in MultiLevelParkingService
@Override
public ParkingSlot findBestAvailableSlot() {
    // Custom allocation logic here
    return customAllocationStrategy();
}
```

## 📋 Future Enhancements

- [ ] Electric vehicle charging station integration
- [ ] Mobile app integration with QR codes
- [ ] Real-time occupancy sensors (IoT integration)
- [ ] Dynamic pricing based on demand
- [ ] Reservation system for future parking
- [ ] Integration with payment gateways
- [ ] Advanced analytics and reporting dashboard

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)  
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

---

**Built with ❤️ using Java, Maven, and JUnit 5**