package com.parkinglot.service;

import com.parkinglot.model.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import java.util.Map;

/**
 * Unit tests for the MultiLevelParkingService class.
 */
class MultiLevelParkingServiceTest {
    
    private MultiLevelParkingService parkingService;
    private Floor groundFloor;
    private Floor firstFloor;
    private Zone groundZoneA;
    private Zone groundZoneB;
    private Zone firstZoneA;
    private Zone firstZoneVIP;
    
    @BeforeEach
    void setUp() {
        parkingService = new MultiLevelParkingService(200);
        
        // Create floors
        groundFloor = new Floor(0, "Ground Floor", 100);
        firstFloor = new Floor(1, "First Floor", 100);
        
        // Create zones
        groundZoneA = new Zone("A", groundFloor, ZoneType.STANDARD);
        groundZoneB = new Zone("B", groundFloor, ZoneType.VIP);
        firstZoneA = new Zone("A", firstFloor, ZoneType.STANDARD);
        firstZoneVIP = new Zone("VIP", firstFloor, ZoneType.VIP);
        
        // Add zones to floors
        groundFloor.addZone(groundZoneA);
        groundFloor.addZone(groundZoneB);
        firstFloor.addZone(firstZoneA);
        firstFloor.addZone(firstZoneVIP);
        
        // Add some slots to zones
        for (int i = 1; i <= 3; i++) {
            groundZoneA.addSlot(new ParkingSlot(i, groundZoneA));
            groundZoneB.addSlot(new ParkingSlot(i + 10, groundZoneB));
            firstZoneA.addSlot(new ParkingSlot(i + 100, firstZoneA));
            firstZoneVIP.addSlot(new ParkingSlot(i + 200, firstZoneVIP));
        }
        
        // Add floors to parking service
        parkingService.addFloor(groundFloor);
        parkingService.addFloor(firstFloor);
    }
    
    @Test
    void testMultiLevelParkingServiceCreation() {
        MultiLevelParkingService service = new MultiLevelParkingService(100);
        assertNotNull(service);
        assertEquals(0, service.getAllFloors().size());
    }
    
    @Test
    void testAddFloor() {
        MultiLevelParkingService service = new MultiLevelParkingService(100);
        Floor floor = new Floor(0, "Test Floor", 50);
        
        service.addFloor(floor);
        
        assertEquals(1, service.getAllFloors().size());
        assertTrue(service.getAllFloors().contains(floor));
    }
    
    @Test
    void testAddNullFloor() {
        assertThrows(IllegalArgumentException.class, () -> 
            parkingService.addFloor(null));
    }
    
    @Test
    void testAddDuplicateFloor() {
        Floor duplicateFloor = new Floor(0, "Duplicate Ground Floor", 75);
        
        assertThrows(IllegalArgumentException.class, () -> 
            parkingService.addFloor(duplicateFloor));
    }
    
    @Test
    void testAddZoneToExistingFloor() {
        Zone newZone = new Zone("C", groundFloor, ZoneType.STANDARD);
        parkingService.addZone(0, newZone);
        
        Floor floor = parkingService.getFloorByNumber(0);
        assertTrue(floor.getZones().contains(newZone));
    }
    
    @Test
    void testAddZoneToNonExistentFloor() {
        Zone newZone = new Zone("C", groundFloor, ZoneType.STANDARD);
        
        assertThrows(IllegalArgumentException.class, () -> 
            parkingService.addZone(99, newZone));
    }
    
    @Test
    void testAddNullZoneToFloor() {
        assertThrows(IllegalArgumentException.class, () -> 
            parkingService.addZone(0, null));
    }
    
    @Test
    void testParkCarMultiLevel() {
        Car car = new Car("ABC123", "Red");
        Ticket ticket = parkingService.parkCar(car);
        
        assertNotNull(ticket);
        assertEquals(car, ticket.getCar());
        assertTrue(ticket.getSlotNumber() > 0);
    }
    
    @Test
    void testParkCarNullCar() {
        assertThrows(IllegalArgumentException.class, () -> 
            parkingService.parkCar(null));
    }
    
    @Test
    void testParkAlreadyParkedCar() {
        Car car = new Car("ABC123", "Red");
        parkingService.parkCar(car);
        
        assertThrows(IllegalStateException.class, () -> 
            parkingService.parkCar(car));
    }
    
    @Test
    void testFindBestAvailableSlot() {
        // Should prioritize ground floor standard zone
        ParkingSlot slot = parkingService.findBestAvailableSlot();
        assertNotNull(slot);
        assertEquals(groundZoneA, slot.getZone());
    }
    
    @Test
    void testFindBestAvailableSlotWithFullStandardZones() {
        // Fill all standard zone slots
        Car car1 = new Car("ABC1", "Red");
        Car car2 = new Car("ABC2", "Blue");
        Car car3 = new Car("ABC3", "Green");
        Car car4 = new Car("ABC4", "Yellow");
        Car car5 = new Car("ABC5", "Purple");
        Car car6 = new Car("ABC6", "Orange");
        
        // Park cars to fill all standard slots
        groundZoneA.getSlots().get(0).parkCar(car1);
        groundZoneA.getSlots().get(1).parkCar(car2);
        groundZoneA.getSlots().get(2).parkCar(car3);
        firstZoneA.getSlots().get(0).parkCar(car4);
        firstZoneA.getSlots().get(1).parkCar(car5);
        firstZoneA.getSlots().get(2).parkCar(car6);
        
        // Should now use VIP zone (ground floor VIP preferred)
        ParkingSlot slot = parkingService.findBestAvailableSlot();
        assertNotNull(slot);
        assertTrue(slot.getZone().getType() == ZoneType.VIP);
        assertEquals(0, slot.getZone().getFloor().getFloorNumber()); // Ground floor VIP
    }
    
    @Test
    void testGetAvailableFloors() {
        List<Floor> availableFloors = parkingService.getAvailableFloors();
        
        assertEquals(2, availableFloors.size());
        assertTrue(availableFloors.contains(groundFloor));
        assertTrue(availableFloors.contains(firstFloor));
    }
    
    @Test
    void testFindOptimalFloor() {
        Floor optimal = parkingService.findOptimalFloor();
        
        assertNotNull(optimal);
        assertEquals(0, optimal.getFloorNumber()); // Should prefer ground floor
    }
    
    @Test
    void testFindOptimalZone() {
        Zone optimal = parkingService.findOptimalZone(groundFloor);
        
        assertNotNull(optimal);
        assertEquals(ZoneType.STANDARD, optimal.getType()); // Should prefer standard over VIP
    }
    
    @Test
    void testGetTotalBuildingCapacity() {
        int totalCapacity = parkingService.getTotalBuildingCapacity();
        
        // Multi-level capacity only (200) - legacy capacity not used in multi-level mode
        assertEquals(200, totalCapacity);
    }
    
    @Test
    void testGetTotalAvailableCapacity() {
        int availableCapacity = parkingService.getTotalAvailableCapacity();
        
        // Only 12 slots in multi-level mode (3 per zone × 4 zones)
        // Legacy slots not used when multi-level floors are configured
        assertEquals(12, availableCapacity);
    }
    
    @Test
    void testGetCapacityByFloor() {
        Map<Floor, Integer> capacityByFloor = parkingService.getCapacityByFloor();
        
        assertEquals(2, capacityByFloor.size());
        assertEquals(6, capacityByFloor.get(groundFloor)); // 3 + 3 slots
        assertEquals(6, capacityByFloor.get(firstFloor)); // 3 + 3 slots
    }
    
    @Test
    void testGetCapacityByZone() {
        Map<Zone, Integer> capacityByZone = parkingService.getCapacityByZone();
        
        assertEquals(4, capacityByZone.size());
        assertEquals(3, capacityByZone.get(groundZoneA));
        assertEquals(3, capacityByZone.get(groundZoneB));
        assertEquals(3, capacityByZone.get(firstZoneA));
        assertEquals(3, capacityByZone.get(firstZoneVIP));
    }
    
    @Test
    void testFindAvailableSlotsByFloor() {
        List<ParkingSlot> slots = parkingService.findAvailableSlotsByFloor(0);
        
        assertEquals(6, slots.size()); // 3 from zone A + 3 from zone B
    }
    
    @Test
    void testFindAvailableSlotsByNonExistentFloor() {
        List<ParkingSlot> slots = parkingService.findAvailableSlotsByFloor(99);
        
        assertEquals(0, slots.size());
    }
    
    @Test
    void testFindAvailableSlotsByZone() {
        List<ParkingSlot> slots = parkingService.findAvailableSlotsByZone(0, "A");
        
        assertEquals(3, slots.size());
        
        // All slots should belong to ground floor zone A
        for (ParkingSlot slot : slots) {
            assertEquals(groundZoneA, slot.getZone());
        }
    }
    
    @Test
    void testFindAvailableSlotsByNonExistentZone() {
        List<ParkingSlot> slots = parkingService.findAvailableSlotsByZone(0, "NonExistent");
        
        assertEquals(0, slots.size());
    }
    
    @Test
    void testGetFloorByNumber() {
        Floor floor = parkingService.getFloorByNumber(0);
        
        assertNotNull(floor);
        assertEquals(groundFloor, floor);
        
        Floor nonExistentFloor = parkingService.getFloorByNumber(99);
        assertNull(nonExistentFloor);
    }
    
    @Test
    void testGetZone() {
        Zone zone = parkingService.getZone(0, "A");
        
        assertNotNull(zone);
        assertEquals(groundZoneA, zone);
        
        Zone nonExistentZone = parkingService.getZone(0, "NonExistent");
        assertNull(nonExistentZone);
    }
    
    @Test
    void testGetAllFloors() {
        List<Floor> floors = parkingService.getAllFloors();
        
        assertEquals(2, floors.size());
        assertTrue(floors.contains(groundFloor));
        assertTrue(floors.contains(firstFloor));
    }
    
    @Test
    void testCapacityUpdatesAfterParking() {
        // Check initial capacity
        int initialCapacity = parkingService.getTotalAvailableCapacity();
        
        Car car = new Car("ABC123", "Red");
        parkingService.parkCar(car);
        
        // Available capacity should decrease by 1
        assertEquals(initialCapacity - 1, parkingService.getTotalAvailableCapacity());
        
        // Floor and zone capacities should also update
        Map<Floor, Integer> capacityByFloor = parkingService.getCapacityByFloor();
        int groundFloorAvailable = capacityByFloor.get(groundFloor);
        int firstFloorAvailable = capacityByFloor.get(firstFloor);
        
        // One floor should have 5 available slots, the other should have 6
        assertTrue((groundFloorAvailable == 5 && firstFloorAvailable == 6) ||
                  (groundFloorAvailable == 6 && firstFloorAvailable == 5));
    }
    
    @Test
    void testFloorPriorityInAllocation() {
        // Park multiple cars and verify they prefer ground floor
        Car car1 = new Car("ABC1", "Red");
        Car car2 = new Car("ABC2", "Blue");
        Car car3 = new Car("ABC3", "Green");
        
        Ticket ticket1 = parkingService.parkCar(car1);
        Ticket ticket2 = parkingService.parkCar(car2);
        Ticket ticket3 = parkingService.parkCar(car3);
        
        // All should be allocated to ground floor zone A (slots 1, 2, 3)
        assertTrue(ticket1.getSlotNumber() >= 1 && ticket1.getSlotNumber() <= 3);
        assertTrue(ticket2.getSlotNumber() >= 1 && ticket2.getSlotNumber() <= 3);
        assertTrue(ticket3.getSlotNumber() >= 1 && ticket3.getSlotNumber() <= 3);
    }
}