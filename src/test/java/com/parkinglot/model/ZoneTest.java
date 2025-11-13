package com.parkinglot.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

/**
 * Unit tests for the Zone class.
 */
class ZoneTest {
    
    private Floor floor;
    private Zone zone;
    
    @BeforeEach
    void setUp() {
        floor = new Floor(1, "First Floor", 100);
        zone = new Zone("A", floor, ZoneType.STANDARD);
    }
    
    @Test
    void testValidZoneCreation() {
        assertEquals("A", zone.getZoneId());
        assertEquals(floor, zone.getFloor());
        assertEquals(ZoneType.STANDARD, zone.getType());
        assertTrue(zone.getSlots().isEmpty());
    }
    
    @Test
    void testZoneCreationWithNullZoneId() {
        assertThrows(IllegalArgumentException.class, () -> 
            new Zone(null, floor, ZoneType.STANDARD));
    }
    
    @Test
    void testZoneCreationWithEmptyZoneId() {
        assertThrows(IllegalArgumentException.class, () -> 
            new Zone("", floor, ZoneType.STANDARD));
    }
    
    @Test
    void testZoneCreationWithWhitespaceZoneId() {
        assertThrows(IllegalArgumentException.class, () -> 
            new Zone("   ", floor, ZoneType.STANDARD));
    }
    
    @Test
    void testZoneCreationWithNullFloor() {
        assertThrows(IllegalArgumentException.class, () -> 
            new Zone("A", null, ZoneType.STANDARD));
    }
    
    @Test
    void testZoneCreationWithNullZoneType() {
        assertThrows(IllegalArgumentException.class, () -> 
            new Zone("A", floor, null));
    }
    
    @Test
    void testZoneIdTrimming() {
        Zone zoneWithSpaces = new Zone("  B1  ", floor, ZoneType.VIP);
        assertEquals("B1", zoneWithSpaces.getZoneId());
    }
    
    @Test
    void testVipZoneCreation() {
        Zone vipZone = new Zone("VIP1", floor, ZoneType.VIP);
        assertEquals("VIP1", vipZone.getZoneId());
        assertEquals(ZoneType.VIP, vipZone.getType());
    }
    
    @Test
    void testAddSlot() {
        ParkingSlot slot = new ParkingSlot(1, zone);
        zone.addSlot(slot);
        
        assertEquals(1, zone.getSlots().size());
        assertTrue(zone.getSlots().contains(slot));
    }
    
    @Test
    void testAddNullSlot() {
        assertThrows(IllegalArgumentException.class, () -> 
            zone.addSlot(null));
    }
    
    @Test
    void testAddMultipleSlots() {
        ParkingSlot slot1 = new ParkingSlot(1, zone);
        ParkingSlot slot2 = new ParkingSlot(2, zone);
        ParkingSlot slot3 = new ParkingSlot(3, zone);
        
        zone.addSlot(slot1);
        zone.addSlot(slot2);
        zone.addSlot(slot3);
        
        assertEquals(3, zone.getSlots().size());
        assertTrue(zone.getSlots().contains(slot1));
        assertTrue(zone.getSlots().contains(slot2));
        assertTrue(zone.getSlots().contains(slot3));
    }
    
    @Test
    void testGetAvailableSlotsEmptyZone() {
        assertEquals(0, zone.getAvailableSlots());
    }
    
    @Test
    void testGetOccupiedSlotsEmptyZone() {
        assertEquals(0, zone.getOccupiedSlots());
    }
    
    @Test
    void testCapacityCalculations() {
        // Add slots to zone
        ParkingSlot slot1 = new ParkingSlot(1, zone);
        ParkingSlot slot2 = new ParkingSlot(2, zone);
        ParkingSlot slot3 = new ParkingSlot(3, zone);
        
        zone.addSlot(slot1);
        zone.addSlot(slot2);
        zone.addSlot(slot3);
        
        // Initially all slots should be available
        assertEquals(3, zone.getAvailableSlots());
        assertEquals(0, zone.getOccupiedSlots());
        
        // Park a car
        Car car1 = new Car("ABC123", "Red");
        slot1.parkCar(car1);
        
        assertEquals(2, zone.getAvailableSlots());
        assertEquals(1, zone.getOccupiedSlots());
        
        // Park another car
        Car car2 = new Car("XYZ789", "Blue");
        slot2.parkCar(car2);
        
        assertEquals(1, zone.getAvailableSlots());
        assertEquals(2, zone.getOccupiedSlots());
        
        // Park third car
        Car car3 = new Car("DEF456", "Green");
        slot3.parkCar(car3);
        
        assertEquals(0, zone.getAvailableSlots());
        assertEquals(3, zone.getOccupiedSlots());
    }
    
    @Test
    void testFindAvailableSlotEmptyZone() {
        assertNull(zone.findAvailableSlot());
    }
    
    @Test
    void testFindAvailableSlotWithAvailableSlots() {
        ParkingSlot slot1 = new ParkingSlot(1, zone);
        ParkingSlot slot2 = new ParkingSlot(2, zone);
        
        zone.addSlot(slot1);
        zone.addSlot(slot2);
        
        ParkingSlot found = zone.findAvailableSlot();
        assertNotNull(found);
        assertTrue(found == slot1 || found == slot2); // Should be one of them
        assertFalse(found.isOccupied());
    }
    
    @Test
    void testFindAvailableSlotWithNoAvailableSlots() {
        ParkingSlot slot1 = new ParkingSlot(1, zone);
        ParkingSlot slot2 = new ParkingSlot(2, zone);
        
        zone.addSlot(slot1);
        zone.addSlot(slot2);
        
        // Park cars in both slots
        Car car1 = new Car("ABC123", "Red");
        Car car2 = new Car("XYZ789", "Blue");
        slot1.parkCar(car1);
        slot2.parkCar(car2);
        
        assertNull(zone.findAvailableSlot());
    }
    
    @Test
    void testGetAvailableSlotsList() {
        ParkingSlot slot1 = new ParkingSlot(1, zone);
        ParkingSlot slot2 = new ParkingSlot(2, zone);
        ParkingSlot slot3 = new ParkingSlot(3, zone);
        
        zone.addSlot(slot1);
        zone.addSlot(slot2);
        zone.addSlot(slot3);
        
        // Initially all slots should be in the available list
        List<ParkingSlot> availableSlots = zone.getAvailableSlotsList();
        assertEquals(3, availableSlots.size());
        assertTrue(availableSlots.contains(slot1));
        assertTrue(availableSlots.contains(slot2));
        assertTrue(availableSlots.contains(slot3));
        
        // Park a car and check again
        Car car = new Car("ABC123", "Red");
        slot2.parkCar(car);
        
        availableSlots = zone.getAvailableSlotsList();
        assertEquals(2, availableSlots.size());
        assertTrue(availableSlots.contains(slot1));
        assertFalse(availableSlots.contains(slot2)); // Should not contain occupied slot
        assertTrue(availableSlots.contains(slot3));
    }
    
    @Test
    void testSlotsListImmutability() {
        ParkingSlot slot = new ParkingSlot(1, zone);
        zone.addSlot(slot);
        
        // Get the slots list and try to modify it
        var slots = zone.getSlots();
        assertEquals(1, slots.size());
        
        // Adding to returned list should not affect the zone's slots
        ParkingSlot anotherSlot = new ParkingSlot(2, zone);
        slots.add(anotherSlot);
        
        // Original zone should still have only one slot
        assertEquals(1, zone.getSlots().size());
    }
    
    @Test
    void testZoneEquality() {
        Floor floor2 = new Floor(2, "Second Floor", 100);
        
        Zone zone1 = new Zone("A", floor, ZoneType.STANDARD);
        Zone zone2 = new Zone("A", floor, ZoneType.VIP); // Same zone ID, same floor, different type
        Zone zone3 = new Zone("B", floor, ZoneType.STANDARD); // Different zone ID, same floor
        Zone zone4 = new Zone("A", floor2, ZoneType.STANDARD); // Same zone ID, different floor
        
        assertEquals(zone1, zone2); // Same zone ID and floor
        assertNotEquals(zone1, zone3); // Different zone ID
        assertNotEquals(zone1, zone4); // Different floor
        assertNotEquals(zone1, null);
        assertNotEquals(zone1, "not a zone");
    }
    
    @Test
    void testZoneHashCode() {
        Zone zone1 = new Zone("A", floor, ZoneType.STANDARD);
        Zone zone2 = new Zone("A", floor, ZoneType.VIP);
        
        assertEquals(zone1.hashCode(), zone2.hashCode()); // Same zone ID and floor
    }
    
    @Test
    void testZoneToString() {
        String result = zone.toString();
        
        assertTrue(result.contains("zoneId='A'"));
        assertTrue(result.contains("floor=First Floor"));
        assertTrue(result.contains("type=Standard Zone"));
        assertTrue(result.contains("slots=0"));
        assertTrue(result.contains("available=0"));
        assertTrue(result.contains("occupied=0"));
    }
}