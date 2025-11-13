package com.parkinglot.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Floor class.
 */
class FloorTest {
    
    private Floor floor;
    
    @BeforeEach
    void setUp() {
        floor = new Floor(1, "First Floor", 100);
    }
    
    @Test
    void testValidFloorCreation() {
        assertEquals(1, floor.getFloorNumber());
        assertEquals("First Floor", floor.getFloorName());
        assertEquals(100, floor.getTotalCapacity());
        assertTrue(floor.getZones().isEmpty());
    }
    
    @Test
    void testGroundFloorCreation() {
        Floor groundFloor = new Floor(0, "Ground Floor", 50);
        assertEquals(0, groundFloor.getFloorNumber());
        assertEquals("Ground Floor", groundFloor.getFloorName());
    }
    
    @Test
    void testBasementFloorCreation() {
        Floor basementFloor = new Floor(-1, "Basement 1", 75);
        assertEquals(-1, basementFloor.getFloorNumber());
        assertEquals("Basement 1", basementFloor.getFloorName());
    }
    
    @Test
    void testFloorCreationWithNullName() {
        assertThrows(IllegalArgumentException.class, () -> 
            new Floor(1, null, 100));
    }
    
    @Test
    void testFloorCreationWithEmptyName() {
        assertThrows(IllegalArgumentException.class, () -> 
            new Floor(1, "", 100));
    }
    
    @Test
    void testFloorCreationWithWhitespaceName() {
        assertThrows(IllegalArgumentException.class, () -> 
            new Floor(1, "   ", 100));
    }
    
    @Test
    void testFloorCreationWithZeroCapacity() {
        assertThrows(IllegalArgumentException.class, () -> 
            new Floor(1, "Test Floor", 0));
    }
    
    @Test
    void testFloorCreationWithNegativeCapacity() {
        assertThrows(IllegalArgumentException.class, () -> 
            new Floor(1, "Test Floor", -10));
    }
    
    @Test
    void testFloorNameTrimming() {
        Floor floorWithSpaces = new Floor(1, "  Test Floor  ", 100);
        assertEquals("Test Floor", floorWithSpaces.getFloorName());
    }
    
    @Test
    void testAddZone() {
        Zone zone = new Zone("A", floor, ZoneType.STANDARD);
        floor.addZone(zone);
        
        assertEquals(1, floor.getZones().size());
        assertTrue(floor.getZones().contains(zone));
    }
    
    @Test
    void testAddNullZone() {
        assertThrows(IllegalArgumentException.class, () -> 
            floor.addZone(null));
    }
    
    @Test
    void testAddMultipleZones() {
        Zone zoneA = new Zone("A", floor, ZoneType.STANDARD);
        Zone zoneB = new Zone("B", floor, ZoneType.VIP);
        
        floor.addZone(zoneA);
        floor.addZone(zoneB);
        
        assertEquals(2, floor.getZones().size());
        assertTrue(floor.getZones().contains(zoneA));
        assertTrue(floor.getZones().contains(zoneB));
    }
    
    @Test
    void testGetAvailableSlotsEmptyFloor() {
        assertEquals(0, floor.getAvailableSlots());
    }
    
    @Test
    void testGetOccupiedSlotsEmptyFloor() {
        assertEquals(0, floor.getOccupiedSlots());
    }
    
    @Test
    void testGetTotalConfiguredSlotsEmptyFloor() {
        assertEquals(0, floor.getTotalConfiguredSlots());
    }
    
    @Test
    void testCapacityCalculationsWithZones() {
        // Create zones with slots
        Zone zoneA = new Zone("A", floor, ZoneType.STANDARD);
        Zone zoneB = new Zone("B", floor, ZoneType.VIP);
        
        // Add slots to zones
        ParkingSlot slot1 = new ParkingSlot(1, zoneA);
        ParkingSlot slot2 = new ParkingSlot(2, zoneA);
        ParkingSlot slot3 = new ParkingSlot(3, zoneB);
        
        zoneA.addSlot(slot1);
        zoneA.addSlot(slot2);
        zoneB.addSlot(slot3);
        
        floor.addZone(zoneA);
        floor.addZone(zoneB);
        
        // Test capacity calculations
        assertEquals(3, floor.getTotalConfiguredSlots());
        assertEquals(3, floor.getAvailableSlots());
        assertEquals(0, floor.getOccupiedSlots());
        
        // Park a car and test again
        Car car = new Car("ABC123", "Red");
        slot1.parkCar(car);
        
        assertEquals(3, floor.getTotalConfiguredSlots());
        assertEquals(2, floor.getAvailableSlots());
        assertEquals(1, floor.getOccupiedSlots());
    }
    
    @Test
    void testZoneListImmutability() {
        Zone zone = new Zone("A", floor, ZoneType.STANDARD);
        floor.addZone(zone);
        
        // Get the zones list and try to modify it
        var zones = floor.getZones();
        assertEquals(1, zones.size());
        
        // Adding to returned list should not affect the floor's zones
        Zone anotherZone = new Zone("B", floor, ZoneType.VIP);
        zones.add(anotherZone);
        
        // Original floor should still have only one zone
        assertEquals(1, floor.getZones().size());
    }
    
    @Test
    void testFloorEquality() {
        Floor floor1 = new Floor(1, "First Floor", 100);
        Floor floor2 = new Floor(1, "Different Name", 200);
        Floor floor3 = new Floor(2, "Second Floor", 100);
        
        assertEquals(floor1, floor2); // Same floor number
        assertNotEquals(floor1, floor3); // Different floor number
        assertNotEquals(floor1, null);
        assertNotEquals(floor1, "not a floor");
    }
    
    @Test
    void testFloorHashCode() {
        Floor floor1 = new Floor(1, "First Floor", 100);
        Floor floor2 = new Floor(1, "Different Name", 200);
        
        assertEquals(floor1.hashCode(), floor2.hashCode()); // Same floor number
    }
    
    @Test
    void testFloorToString() {
        String result = floor.toString();
        
        assertTrue(result.contains("floorNumber=1"));
        assertTrue(result.contains("floorName='First Floor'"));
        assertTrue(result.contains("totalCapacity=100"));
        assertTrue(result.contains("zones=0"));
        assertTrue(result.contains("available=0"));
        assertTrue(result.contains("occupied=0"));
    }
}