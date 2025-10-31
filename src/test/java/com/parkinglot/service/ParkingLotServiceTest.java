package com.parkinglot.service;

import com.parkinglot.model.Car;
import com.parkinglot.model.Ticket;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.BeforeEach;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the ParkingLotService class.
 */
@DisplayName("ParkingLotService Tests")
class ParkingLotServiceTest {
    
    private ParkingLotService parkingLotService;
    
    @BeforeEach
    void setUp() {
        parkingLotService = new ParkingLotService(5);
    }
    
    @Test
    @DisplayName("Should create parking lot with valid capacity")
    void shouldCreateParkingLotWithValidCapacity() {
        // Given
        int capacity = 10;
        
        // When
        ParkingLotService service = new ParkingLotService(capacity);
        
        // Then
        assertEquals(capacity, service.getAvailableSlots());
        assertTrue(service.isEmpty());
        assertFalse(service.isFull());
    }
    
    @Test
    @DisplayName("Should throw exception for invalid capacity")
    void shouldThrowExceptionForInvalidCapacity() {
        // When & Then
        assertThrows(IllegalArgumentException.class, () -> new ParkingLotService(0));
        assertThrows(IllegalArgumentException.class, () -> new ParkingLotService(-1));
    }
    
    @Test
    @DisplayName("Should park car successfully")
    void shouldParkCarSuccessfully() {
        // Given
        Car car = new Car("ABC-123", "Red");
        
        // When
        Ticket ticket = parkingLotService.parkCar(car);
        
        // Then
        assertNotNull(ticket);
        assertEquals(1, ticket.getSlotNumber()); // Should get nearest slot
        assertEquals(car, ticket.getCar());
        assertNotNull(ticket.getTicketId());
        assertNotNull(ticket.getIssueTime());
        assertEquals(4, parkingLotService.getAvailableSlots());
        assertFalse(parkingLotService.isEmpty());
    }
    
    @Test
    @DisplayName("Should allocate nearest available slot")
    void shouldAllocateNearestAvailableSlot() {
        // Given
        Car car1 = new Car("ABC-123", "Red");
        Car car2 = new Car("XYZ-789", "Blue");
        Car car3 = new Car("DEF-456", "Green");
        
        // When
        Ticket ticket1 = parkingLotService.parkCar(car1);
        Ticket ticket2 = parkingLotService.parkCar(car2);
        Ticket ticket3 = parkingLotService.parkCar(car3);
        
        // Then
        assertEquals(1, ticket1.getSlotNumber());
        assertEquals(2, ticket2.getSlotNumber());
        assertEquals(3, ticket3.getSlotNumber());
    }
    
    @Test
    @DisplayName("Should allocate slot after car exits")
    void shouldAllocateSlotAfterCarExits() {
        // Given
        Car car1 = new Car("ABC-123", "Red");
        Car car2 = new Car("XYZ-789", "Blue");
        Car car3 = new Car("DEF-456", "Green");
        
        Ticket ticket1 = parkingLotService.parkCar(car1);
        Ticket ticket2 = parkingLotService.parkCar(car2);
        
        // When - car from slot 1 exits
        parkingLotService.exitCar(ticket1.getTicketId());
        Ticket ticket3 = parkingLotService.parkCar(car3);
        
        // Then - new car should get slot 1
        assertEquals(1, ticket3.getSlotNumber());
    }
    
    @Test
    @DisplayName("Should throw exception when parking lot is full")
    void shouldThrowExceptionWhenParkingLotIsFull() {
        // Given - fill all slots
        for (int i = 1; i <= 5; i++) {
            parkingLotService.parkCar(new Car("CAR-" + i, "Color" + i));
        }
        Car additionalCar = new Car("EXTRA-CAR", "Red");
        
        // When & Then
        assertTrue(parkingLotService.isFull());
        assertThrows(IllegalStateException.class, () -> parkingLotService.parkCar(additionalCar));
    }
    
    @Test
    @DisplayName("Should throw exception when parking same car twice")
    void shouldThrowExceptionWhenParkingSameCarTwice() {
        // Given
        Car car = new Car("ABC-123", "Red");
        parkingLotService.parkCar(car);
        Car sameCar = new Car("ABC-123", "Blue"); // Same registration, different color
        
        // When & Then
        IllegalStateException exception = assertThrows(IllegalStateException.class, 
            () -> parkingLotService.parkCar(sameCar));
        assertTrue(exception.getMessage().contains("already parked"));
    }
    
    @Test
    @DisplayName("Should throw exception for null car")
    void shouldThrowExceptionForNullCar() {
        // When & Then
        assertThrows(IllegalArgumentException.class, () -> parkingLotService.parkCar(null));
    }
    
    @Test
    @DisplayName("Should exit car successfully")
    void shouldExitCarSuccessfully() {
        // Given
        Car car = new Car("ABC-123", "Red");
        Ticket ticket = parkingLotService.parkCar(car);
        
        // When
        Car exitedCar = parkingLotService.exitCar(ticket.getTicketId());
        
        // Then
        assertEquals(car, exitedCar);
        assertEquals(5, parkingLotService.getAvailableSlots());
        assertTrue(parkingLotService.isEmpty());
    }
    
    @Test
    @DisplayName("Should throw exception for invalid ticket ID")
    void shouldThrowExceptionForInvalidTicketId() {
        // When & Then
        assertThrows(IllegalArgumentException.class, () -> parkingLotService.exitCar("INVALID"));
        assertThrows(IllegalArgumentException.class, () -> parkingLotService.exitCar(null));
        assertThrows(IllegalArgumentException.class, () -> parkingLotService.exitCar(""));
    }
    
    @Test
    @DisplayName("Should find registration numbers by color")
    void shouldFindRegistrationNumbersByColor() {
        // Given
        parkingLotService.parkCar(new Car("ABC-123", "Red"));
        parkingLotService.parkCar(new Car("XYZ-789", "Blue"));
        parkingLotService.parkCar(new Car("DEF-456", "Red"));
        parkingLotService.parkCar(new Car("GHI-789", "Green"));
        
        // When
        List<String> redCars = parkingLotService.getRegistrationNumbersByColor("Red");
        List<String> yellowCars = parkingLotService.getRegistrationNumbersByColor("Yellow");
        
        // Then
        assertEquals(2, redCars.size());
        assertTrue(redCars.contains("ABC-123"));
        assertTrue(redCars.contains("DEF-456"));
        assertTrue(yellowCars.isEmpty());
    }
    
    @Test
    @DisplayName("Should find registration numbers by color case insensitive")
    void shouldFindRegistrationNumbersByColorCaseInsensitive() {
        // Given
        parkingLotService.parkCar(new Car("ABC-123", "Red"));
        
        // When
        List<String> redCars = parkingLotService.getRegistrationNumbersByColor("red");
        List<String> redCarsUpper = parkingLotService.getRegistrationNumbersByColor("RED");
        
        // Then
        assertEquals(1, redCars.size());
        assertEquals(1, redCarsUpper.size());
        assertTrue(redCars.contains("ABC-123"));
        assertTrue(redCarsUpper.contains("ABC-123"));
    }
    
    @Test
    @DisplayName("Should find slot by registration number")
    void shouldFindSlotByRegistrationNumber() {
        // Given
        parkingLotService.parkCar(new Car("ABC-123", "Red"));
        parkingLotService.parkCar(new Car("XYZ-789", "Blue"));
        
        // When
        int slot1 = parkingLotService.getSlotByRegistrationNumber("ABC-123");
        int slot2 = parkingLotService.getSlotByRegistrationNumber("XYZ-789");
        int invalidSlot = parkingLotService.getSlotByRegistrationNumber("INVALID");
        
        // Then
        assertEquals(1, slot1);
        assertEquals(2, slot2);
        assertEquals(-1, invalidSlot);
    }
    
    @Test
    @DisplayName("Should find slot by registration number case insensitive")
    void shouldFindSlotByRegistrationNumberCaseInsensitive() {
        // Given
        parkingLotService.parkCar(new Car("ABC-123", "Red"));
        
        // When
        int slot = parkingLotService.getSlotByRegistrationNumber("abc-123");
        
        // Then
        assertEquals(1, slot);
    }
    
    @Test
    @DisplayName("Should find slots by color")
    void shouldFindSlotsByColor() {
        // Given
        parkingLotService.parkCar(new Car("ABC-123", "Red"));
        parkingLotService.parkCar(new Car("XYZ-789", "Blue"));
        parkingLotService.parkCar(new Car("DEF-456", "Red"));
        
        // When
        List<Integer> redSlots = parkingLotService.getSlotsByColor("Red");
        List<Integer> blueSlots = parkingLotService.getSlotsByColor("Blue");
        List<Integer> yellowSlots = parkingLotService.getSlotsByColor("Yellow");
        
        // Then
        assertEquals(2, redSlots.size());
        assertTrue(redSlots.contains(1));
        assertTrue(redSlots.contains(3));
        assertEquals(1, blueSlots.size());
        assertTrue(blueSlots.contains(2));
        assertTrue(yellowSlots.isEmpty());
    }
    
    @Test
    @DisplayName("Should get parking lot status")
    void shouldGetParkingLotStatus() {
        // Given
        Car car1 = new Car("ABC-123", "Red");
        Car car2 = new Car("XYZ-789", "Blue");
        parkingLotService.parkCar(car1);
        parkingLotService.parkCar(car2);
        
        // When
        Map<Integer, Car> status = parkingLotService.getParkingLotStatus();
        
        // Then
        assertEquals(2, status.size());
        assertEquals(car1, status.get(1));
        assertEquals(car2, status.get(2));
    }
    
    @Test
    @DisplayName("Should handle null and empty inputs gracefully")
    void shouldHandleNullAndEmptyInputsGracefully() {
        // When & Then
        assertTrue(parkingLotService.getRegistrationNumbersByColor(null).isEmpty());
        assertTrue(parkingLotService.getRegistrationNumbersByColor("").isEmpty());
        assertTrue(parkingLotService.getSlotsByColor(null).isEmpty());
        assertTrue(parkingLotService.getSlotsByColor("").isEmpty());
        assertEquals(-1, parkingLotService.getSlotByRegistrationNumber(null));
        assertEquals(-1, parkingLotService.getSlotByRegistrationNumber(""));
    }
}