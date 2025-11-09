package com.parkinglot;

import com.parkinglot.model.*;
import com.parkinglot.service.MultiLevelParkingService;

/**
 * Demonstration class showcasing the Multi-Level Parking Management System features.
 */
public class MultiLevelDemo {
    
    public static void main(String[] args) {
        System.out.println("=== Multi-Level Parking System Demo ===\n");
        
        // Create multi-level parking service
        MultiLevelParkingService parkingService = new MultiLevelParkingService(1000);
        
        // Create floors and zones
        setupParkingStructure(parkingService);
        
        // Show initial status
        showSystemStatus(parkingService);
        
        // Demonstrate parking cars
        demonstrateParking(parkingService);
        
        // Show final status
        System.out.println("\n=== Final Status ===");
        showSystemStatus(parkingService);
    }
    
    private static void setupParkingStructure(MultiLevelParkingService parkingService) {
        System.out.println("Setting up multi-level parking structure...\n");
        
        // Ground Floor
        Floor groundFloor = new Floor(0, "Ground Floor", 100);
        Zone groundZoneA = new Zone("A", groundFloor, ZoneType.STANDARD);
        Zone groundZoneVIP = new Zone("VIP", groundFloor, ZoneType.VIP);
        
        // Add slots to ground floor
        for (int i = 1; i <= 5; i++) {
            groundZoneA.addSlot(new ParkingSlot(i, groundZoneA));
        }
        for (int i = 6; i <= 8; i++) {
            groundZoneVIP.addSlot(new ParkingSlot(i, groundZoneVIP));
        }
        
        groundFloor.addZone(groundZoneA);
        groundFloor.addZone(groundZoneVIP);
        parkingService.addFloor(groundFloor);
        
        // First Floor
        Floor firstFloor = new Floor(1, "First Floor", 80);
        Zone firstZoneA = new Zone("A", firstFloor, ZoneType.STANDARD);
        Zone firstZoneB = new Zone("B", firstFloor, ZoneType.STANDARD);
        
        // Add slots to first floor
        for (int i = 101; i <= 103; i++) {
            firstZoneA.addSlot(new ParkingSlot(i, firstZoneA));
        }
        for (int i = 104; i <= 106; i++) {
            firstZoneB.addSlot(new ParkingSlot(i, firstZoneB));
        }
        
        firstFloor.addZone(firstZoneA);
        firstFloor.addZone(firstZoneB);
        parkingService.addFloor(firstFloor);
        
        System.out.println("✓ Ground Floor created with zones A (Standard) and VIP");
        System.out.println("✓ First Floor created with zones A and B (Standard)");
        System.out.println("✓ Total configured slots: " + 
            (groundZoneA.getSlots().size() + groundZoneVIP.getSlots().size() + 
             firstZoneA.getSlots().size() + firstZoneB.getSlots().size()));
    }
    
    private static void showSystemStatus(MultiLevelParkingService parkingService) {
        System.out.println("--- System Status ---");
        System.out.println("Total Building Capacity: " + parkingService.getTotalBuildingCapacity());
        System.out.println("Total Available Slots: " + parkingService.getTotalAvailableCapacity());
        
        System.out.println("\nFloor Details:");
        for (Floor floor : parkingService.getAllFloors()) {
            System.out.printf("  %s: %d available, %d occupied%n", 
                floor.getFloorName(), floor.getAvailableSlots(), floor.getOccupiedSlots());
            
            for (Zone zone : floor.getZones()) {
                System.out.printf("    Zone %s (%s): %d available%n",
                    zone.getZoneId(), zone.getType().getDisplayName(), zone.getAvailableSlots());
            }
        }
        System.out.println();
    }
    
    private static void demonstrateParking(MultiLevelParkingService parkingService) {
        System.out.println("=== Demonstrating Smart Parking Allocation ===\n");
        
        // Park cars and show allocation strategy
        String[] cars = {
            "ABC123:Red", "XYZ789:Blue", "DEF456:Green", 
            "GHI789:White", "JKL012:Black", "MNO345:Silver",
            "PQR678:Yellow", "STU901:Purple", "VWX234:Orange"
        };
        
        for (String carInfo : cars) {
            String[] parts = carInfo.split(":");
            Car car = new Car(parts[0], parts[1]);
            
            try {
                Ticket ticket = parkingService.parkCar(car);
                ParkingSlot slot = findSlotInSystem(parkingService, ticket.getSlotNumber());
                
                System.out.printf("✓ Parked %s (%s) in slot %d", 
                    car.getRegistrationNumber(), car.getColor(), ticket.getSlotNumber());
                
                if (slot != null && slot.getZone() != null) {
                    System.out.printf(" [%s - Zone %s (%s)]%n",
                        slot.getZone().getFloor().getFloorName(),
                        slot.getZone().getZoneId(),
                        slot.getZone().getType().getDisplayName());
                } else {
                    System.out.println(" [Legacy slot]");
                }
                
            } catch (Exception e) {
                System.out.println("✗ Failed to park " + car.getRegistrationNumber() + ": " + e.getMessage());
            }
        }
        
        System.out.println("\n--- Parking Allocation Analysis ---");
        System.out.println("Notice how the system prioritizes:");
        System.out.println("1. Ground floor standard zones first");
        System.out.println("2. Then higher floors standard zones");
        System.out.println("3. Finally VIP zones when standard zones are full");
    }
    
    private static ParkingSlot findSlotInSystem(MultiLevelParkingService parkingService, int slotNumber) {
        for (Floor floor : parkingService.getAllFloors()) {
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
}