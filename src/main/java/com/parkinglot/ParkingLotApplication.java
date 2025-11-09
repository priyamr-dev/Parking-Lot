package com.parkinglot;

import com.parkinglot.model.*;
import com.parkinglot.service.MultiLevelParkingService;
import com.parkinglot.service.ParkingLotService;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * Main application class for the Parking Lot Management System.
 */
public class ParkingLotApplication {
    private static final Scanner scanner = new Scanner(System.in);
    private static ParkingLotService parkingLotService;
    private static MultiLevelParkingService multiLevelService;
    
    public static void main(String[] args) {
        System.out.println("=== Multi-Level Parking Lot Management System ===");
        
        // Choose parking system type
        System.out.println("Choose parking system:");
        System.out.println("1. Single Level Parking (Classic)");
        System.out.println("2. Multi-Level Parking (Advanced)");
        System.out.print("Enter your choice: ");
        int systemChoice = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        if (systemChoice == 1) {
            initializeSingleLevel();
        } else if (systemChoice == 2) {
            initializeMultiLevel();
        } else {
            System.out.println("Invalid choice! Starting with single level system.");
            initializeSingleLevel();
        }
        
        // Main menu loop
        while (true) {
            if (multiLevelService != null) {
                showMultiLevelMenu();
            } else {
                showMenu();
            }
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            try {
                if (multiLevelService != null) {
                    handleMultiLevelChoice(choice);
                } else {
                    handleSingleLevelChoice(choice);
                }
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
            }
            
            System.out.println();
        }
    }
    
    private static void initializeSingleLevel() {
        System.out.print("Enter parking lot capacity: ");
        int capacity = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        parkingLotService = new ParkingLotService(capacity);
        System.out.println("Single level parking lot created with capacity: " + capacity);
    }
    
    private static void initializeMultiLevel() {
        System.out.print("Enter total building capacity: ");
        int capacity = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        multiLevelService = new MultiLevelParkingService(capacity);
        
        // Create sample multi-level structure
        createSampleMultiLevelStructure();
        
        System.out.println("Multi-level parking facility initialized!");
        System.out.println("Building capacity: " + multiLevelService.getTotalBuildingCapacity());
        System.out.println("Available slots: " + multiLevelService.getTotalAvailableCapacity());
    }
    
    private static void createSampleMultiLevelStructure() {
        // Create Ground Floor
        Floor groundFloor = new Floor(0, "Ground Floor", 100);
        Zone groundZoneA = new Zone("A", groundFloor, ZoneType.STANDARD);
        Zone groundZoneB = new Zone("B", groundFloor, ZoneType.VIP);
        
        // Add slots to ground floor zones
        for (int i = 1; i <= 10; i++) {
            groundZoneA.addSlot(new ParkingSlot(i, groundZoneA));
        }
        for (int i = 11; i <= 15; i++) {
            groundZoneB.addSlot(new ParkingSlot(i, groundZoneB));
        }
        
        groundFloor.addZone(groundZoneA);
        groundFloor.addZone(groundZoneB);
        multiLevelService.addFloor(groundFloor);
        
        // Create First Floor
        Floor firstFloor = new Floor(1, "First Floor", 80);
        Zone firstZoneA = new Zone("A", firstFloor, ZoneType.STANDARD);
        Zone firstZoneVIP = new Zone("VIP", firstFloor, ZoneType.VIP);
        
        // Add slots to first floor zones
        for (int i = 101; i <= 110; i++) {
            firstZoneA.addSlot(new ParkingSlot(i, firstZoneA));
        }
        for (int i = 111; i <= 115; i++) {
            firstZoneVIP.addSlot(new ParkingSlot(i, firstZoneVIP));
        }
        
        firstFloor.addZone(firstZoneA);
        firstFloor.addZone(firstZoneVIP);
        multiLevelService.addFloor(firstFloor);
        
        // Create Second Floor
        Floor secondFloor = new Floor(2, "Second Floor", 60);
        Zone secondZoneA = new Zone("A", secondFloor, ZoneType.STANDARD);
        
        // Add slots to second floor
        for (int i = 201; i <= 210; i++) {
            secondZoneA.addSlot(new ParkingSlot(i, secondZoneA));
        }
        
        secondFloor.addZone(secondZoneA);
        multiLevelService.addFloor(secondFloor);
        
        System.out.println("Sample structure created:");
        System.out.println("- Ground Floor: Zones A (Standard), B (VIP)");
        System.out.println("- First Floor: Zones A (Standard), VIP (VIP)");  
        System.out.println("- Second Floor: Zone A (Standard)");
    }
    
    private static void handleSingleLevelChoice(int choice) {
        switch (choice) {
            case 1:
                parkCar();
                break;
            case 2:
                exitCar();
                break;
            case 3:
                findCarsByColor();
                break;
            case 4:
                findSlotByRegistration();
                break;
            case 5:
                findSlotsByColor();
                break;
            case 6:
                showParkingStatus();
                break;
            case 7:
                System.out.println("Thank you for using Parking Lot Management System!");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid choice! Please try again.");
        }
    }
    
    private static void handleMultiLevelChoice(int choice) {
        switch (choice) {
            case 1:
                parkCarMultiLevel();
                break;
            case 2:
                exitCar();
                break;
            case 3:
                showMultiLevelStatus();
                break;
            case 4:
                showFloorStatus();
                break;
            case 5:
                showZoneStatus();
                break;
            case 6:
                findCarsByColor();
                break;
            case 7:
                findSlotByRegistration();
                break;
            case 8:
                findSlotsByColor();
                break;
            case 9:
                System.out.println("Thank you for using Multi-Level Parking Management System!");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid choice! Please try again.");
        }
    }
    
    private static void showMenu() {
        System.out.println("\n=== Single Level Menu ===");
        System.out.println("1. Park a car");
        System.out.println("2. Exit a car");
        System.out.println("3. Find cars by color");
        System.out.println("4. Find slot by registration number");
        System.out.println("5. Find slots by color");
        System.out.println("6. Show parking status");
        System.out.println("7. Exit");
        System.out.print("Enter your choice: ");
    }
    
    private static void showMultiLevelMenu() {
        System.out.println("\n=== Multi-Level Menu ===");
        System.out.println("1. Park a car");
        System.out.println("2. Exit a car");
        System.out.println("3. Show multi-level status");
        System.out.println("4. Show floor status");
        System.out.println("5. Show zone status");
        System.out.println("6. Find cars by color");
        System.out.println("7. Find slot by registration number");
        System.out.println("8. Find slots by color");
        System.out.println("9. Exit");
        System.out.print("Enter your choice: ");
    }
    
    private static void parkCar() {
        System.out.print("Enter car registration number: ");
        String registrationNumber = scanner.nextLine();
        
        System.out.print("Enter car color: ");
        String color = scanner.nextLine();
        
        Car car = new Car(registrationNumber, color);
        Ticket ticket = parkingLotService.parkCar(car);
        
        System.out.println("Car parked successfully!");
        System.out.println("Ticket ID: " + ticket.getTicketId());
        System.out.println("Slot Number: " + ticket.getSlotNumber());
        System.out.println("Issue Time: " + ticket.getIssueTime());
    }
    
    private static void parkCarMultiLevel() {
        System.out.print("Enter car registration number: ");
        String registrationNumber = scanner.nextLine();
        
        System.out.print("Enter car color: ");
        String color = scanner.nextLine();
        
        Car car = new Car(registrationNumber, color);
        Ticket ticket = multiLevelService.parkCar(car);
        
        System.out.println("Car parked successfully in multi-level facility!");
        System.out.println("Ticket ID: " + ticket.getTicketId());
        System.out.println("Slot Number: " + ticket.getSlotNumber());
        
        // Find which zone/floor the slot is on
        ParkingSlot slot = findSlotInMultiLevel(ticket.getSlotNumber());
        if (slot != null && slot.getZone() != null) {
            System.out.println("Location: Floor " + slot.getZone().getFloor().getFloorName() + 
                             ", Zone " + slot.getZone().getZoneId() + 
                             " (" + slot.getZone().getType().getDisplayName() + ")");
        }
        
        System.out.println("Issue Time: " + ticket.getIssueTime());
    }
    
    private static ParkingSlot findSlotInMultiLevel(int slotNumber) {
        for (Floor floor : multiLevelService.getAllFloors()) {
            for (Zone zone : floor.getZones()) {
                for (ParkingSlot slot : zone.getSlots()) {
                    if (slot.getSlotNumber() == slotNumber) {
                        return slot;
                    }
                }
            }
        }
        return null;
    }
    
    private static void exitCar() {
        System.out.print("Enter ticket ID: ");
        String ticketId = scanner.nextLine();
        
        Car exitedCar;
        if (multiLevelService != null) {
            exitedCar = multiLevelService.exitCar(ticketId);
        } else {
            exitedCar = parkingLotService.exitCar(ticketId);
        }
        
        System.out.println("Car exited successfully!");
        System.out.println("Registration Number: " + exitedCar.getRegistrationNumber());
        System.out.println("Color: " + exitedCar.getColor());
    }
    
    private static void findCarsByColor() {
        System.out.print("Enter color to search: ");
        String color = scanner.nextLine();
        
        List<String> registrationNumbers;
        if (multiLevelService != null) {
            registrationNumbers = multiLevelService.getRegistrationNumbersByColor(color);
        } else {
            registrationNumbers = parkingLotService.getRegistrationNumbersByColor(color);
        }
        
        if (registrationNumbers.isEmpty()) {
            System.out.println("No cars found with color: " + color);
        } else {
            System.out.println("Cars with color " + color + ":");
            registrationNumbers.forEach(System.out::println);
        }
    }
    
    private static void findSlotByRegistration() {
        System.out.print("Enter registration number: ");
        String registrationNumber = scanner.nextLine();
        
        int slotNumber;
        if (multiLevelService != null) {
            slotNumber = multiLevelService.getSlotByRegistrationNumber(registrationNumber);
        } else {
            slotNumber = parkingLotService.getSlotByRegistrationNumber(registrationNumber);
        }
        
        if (slotNumber == -1) {
            System.out.println("Car with registration " + registrationNumber + " not found");
        } else {
            System.out.println("Car with registration " + registrationNumber + " is in slot: " + slotNumber);
            
            // For multi-level, show location details
            if (multiLevelService != null) {
                ParkingSlot slot = findSlotInMultiLevel(slotNumber);
                if (slot != null && slot.getZone() != null) {
                    System.out.println("Location: Floor " + slot.getZone().getFloor().getFloorName() + 
                                     ", Zone " + slot.getZone().getZoneId() + 
                                     " (" + slot.getZone().getType().getDisplayName() + ")");
                }
            }
        }
    }
    
    private static void findSlotsByColor() {
        System.out.print("Enter color to search: ");
        String color = scanner.nextLine();
        
        List<Integer> slotNumbers;
        if (multiLevelService != null) {
            slotNumbers = multiLevelService.getSlotsByColor(color);
        } else {
            slotNumbers = parkingLotService.getSlotsByColor(color);
        }
        
        if (slotNumbers.isEmpty()) {
            System.out.println("No slots found with cars of color: " + color);
        } else {
            System.out.println("Slots with cars of color " + color + ":");
            slotNumbers.forEach(System.out::println);
        }
    }
    
    private static void showParkingStatus() {
        Map<Integer, Car> status = parkingLotService.getParkingLotStatus();
        
        if (status.isEmpty()) {
            System.out.println("Parking lot is empty");
        } else {
            System.out.println("Current parking status:");
            System.out.println("Slot\tRegistration\tColor");
            System.out.println("----\t------------\t-----");
            status.forEach((slot, car) -> 
                System.out.println(slot + "\t" + car.getRegistrationNumber() + "\t\t" + car.getColor())
            );
        }
        
        System.out.println("\nAvailable slots: " + parkingLotService.getAvailableSlots());
    }
    
    private static void showMultiLevelStatus() {
        System.out.println("\n=== Multi-Level Parking Status ===");
        System.out.println("Total Building Capacity: " + multiLevelService.getTotalBuildingCapacity());
        System.out.println("Total Available Slots: " + multiLevelService.getTotalAvailableCapacity());
        System.out.println("Total Occupied Slots: " + (multiLevelService.getTotalBuildingCapacity() - multiLevelService.getTotalAvailableCapacity()));
        
        System.out.println("\n--- Floor Summary ---");
        Map<Floor, Integer> capacityByFloor = multiLevelService.getCapacityByFloor();
        for (Floor floor : multiLevelService.getAllFloors()) {
            int available = capacityByFloor.get(floor);
            int total = floor.getTotalConfiguredSlots();
            int occupied = total - available;
            
            System.out.printf("Floor %d (%s): %d/%d occupied (%d available)%n", 
                floor.getFloorNumber(), floor.getFloorName(), occupied, total, available);
        }
    }
    
    private static void showFloorStatus() {
        System.out.println("\n=== Floor Status ===");
        List<Floor> floors = multiLevelService.getAllFloors();
        
        if (floors.isEmpty()) {
            System.out.println("No floors configured.");
            return;
        }
        
        for (Floor floor : floors) {
            System.out.println("\nFloor " + floor.getFloorNumber() + " (" + floor.getFloorName() + "):");
            System.out.println("  Capacity: " + floor.getTotalCapacity());
            System.out.println("  Configured Slots: " + floor.getTotalConfiguredSlots());
            System.out.println("  Available Slots: " + floor.getAvailableSlots());
            System.out.println("  Occupied Slots: " + floor.getOccupiedSlots());
            System.out.println("  Zones: " + floor.getZones().size());
            
            for (Zone zone : floor.getZones()) {
                System.out.printf("    Zone %s (%s): %d available, %d occupied%n",
                    zone.getZoneId(), zone.getType().getDisplayName(), 
                    zone.getAvailableSlots(), zone.getOccupiedSlots());
            }
        }
    }
    
    private static void showZoneStatus() {
        System.out.println("\n=== Zone Status ===");
        
        System.out.print("Enter floor number: ");
        int floorNumber = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        Floor floor = multiLevelService.getFloorByNumber(floorNumber);
        if (floor == null) {
            System.out.println("Floor " + floorNumber + " not found.");
            return;
        }
        
        System.out.println("Zones on Floor " + floorNumber + " (" + floor.getFloorName() + "):");
        
        for (Zone zone : floor.getZones()) {
            System.out.println("\nZone " + zone.getZoneId() + " (" + zone.getType().getDisplayName() + "):");
            System.out.println("  Total Slots: " + zone.getSlots().size());
            System.out.println("  Available: " + zone.getAvailableSlots());
            System.out.println("  Occupied: " + zone.getOccupiedSlots());
            
            // Show occupied slots details
            List<ParkingSlot> occupiedSlots = zone.getSlots().stream()
                .filter(ParkingSlot::isOccupied)
                .toList();
                
            if (!occupiedSlots.isEmpty()) {
                System.out.println("  Occupied Slots:");
                for (ParkingSlot slot : occupiedSlots) {
                    Car car = slot.getParkedCar();
                    System.out.printf("    Slot %d: %s (%s)%n", 
                        slot.getSlotNumber(), car.getRegistrationNumber(), car.getColor());
                }
            }
        }
    }
}