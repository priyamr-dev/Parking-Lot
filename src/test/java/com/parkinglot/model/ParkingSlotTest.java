package com.parkinglot.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the ParkingSlot class.
 */
@DisplayName("ParkingSlot Tests")
class ParkingSlotTest {
    
    private ParkingSlot parkingSlot;
    private Car testCar;
    
    @BeforeEach
    void setUp() {
        parkingSlot = new ParkingSlot(1);
        testCar = new Car("ABC-123", "Red");
    }
    
    @Test
    @DisplayName("Should create parking slot with valid slot number")
    void shouldCreateParkingSlotWithValidSlotNumber() {
        // Given
        int slotNumber = 5;
        
        // When
        ParkingSlot slot = new ParkingSlot(slotNumber);
        
        // Then
        assertEquals(slotNumber, slot.getSlotNumber());
        assertFalse(slot.isOccupied());
        assertNull(slot.getParkedCar());
    }
    
    @Test
    @DisplayName("Should throw exception for invalid slot number")
    void shouldThrowExceptionForInvalidSlotNumber() {
        // When & Then
        assertThrows(IllegalArgumentException.class, () -> new ParkingSlot(0));
        assertThrows(IllegalArgumentException.class, () -> new ParkingSlot(-1));
    }
    
    @Test
    @DisplayName("Should park car successfully")
    void shouldParkCarSuccessfully() {
        // When
        parkingSlot.parkCar(testCar);
        
        // Then
        assertTrue(parkingSlot.isOccupied());
        assertEquals(testCar, parkingSlot.getParkedCar());
    }
    
    @Test
    @DisplayName("Should throw exception when parking null car")
    void shouldThrowExceptionWhenParkingNullCar() {
        // When & Then
        assertThrows(IllegalArgumentException.class, () -> parkingSlot.parkCar(null));
    }
    
    @Test
    @DisplayName("Should throw exception when parking in occupied slot")
    void shouldThrowExceptionWhenParkingInOccupiedSlot() {
        // Given
        parkingSlot.parkCar(testCar);
        Car anotherCar = new Car("XYZ-789", "Blue");
        
        // When & Then
        IllegalStateException exception = assertThrows(IllegalStateException.class, 
            () -> parkingSlot.parkCar(anotherCar));
        assertTrue(exception.getMessage().contains("already occupied"));
    }
    
    @Test
    @DisplayName("Should remove car successfully")
    void shouldRemoveCarSuccessfully() {
        // Given
        parkingSlot.parkCar(testCar);
        
        // When
        Car removedCar = parkingSlot.removeCar();
        
        // Then
        assertEquals(testCar, removedCar);
        assertFalse(parkingSlot.isOccupied());
        assertNull(parkingSlot.getParkedCar());
    }
    
    @Test
    @DisplayName("Should return null when removing car from empty slot")
    void shouldReturnNullWhenRemovingCarFromEmptySlot() {
        // When
        Car removedCar = parkingSlot.removeCar();
        
        // Then
        assertNull(removedCar);
        assertFalse(parkingSlot.isOccupied());
    }
    
    @Test
    @DisplayName("Should allow parking after removing car")
    void shouldAllowParkingAfterRemovingCar() {
        // Given
        parkingSlot.parkCar(testCar);
        parkingSlot.removeCar();
        Car newCar = new Car("NEW-123", "Green");
        
        // When
        parkingSlot.parkCar(newCar);
        
        // Then
        assertTrue(parkingSlot.isOccupied());
        assertEquals(newCar, parkingSlot.getParkedCar());
    }
    
    @Test
    @DisplayName("Should have meaningful toString representation")
    void shouldHaveMeaningfulToString() {
        // Given
        parkingSlot.parkCar(testCar);
        
        // When
        String toString = parkingSlot.toString();
        
        // Then
        assertTrue(toString.contains("ParkingSlot"));
        assertTrue(toString.contains("1"));
        assertTrue(toString.contains("true"));
    }
}