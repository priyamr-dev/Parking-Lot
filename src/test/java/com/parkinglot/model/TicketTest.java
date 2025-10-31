package com.parkinglot.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.BeforeEach;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Ticket class.
 */
@DisplayName("Ticket Tests")
class TicketTest {
    
    private Car testCar;
    private LocalDateTime testTime;
    
    @BeforeEach
    void setUp() {
        testCar = new Car("ABC-123", "Red");
        testTime = LocalDateTime.now();
    }
    
    @Test
    @DisplayName("Should create ticket with valid details")
    void shouldCreateTicketWithValidDetails() {
        // Given
        String ticketId = "TICKET_001";
        int slotNumber = 5;
        
        // When
        Ticket ticket = new Ticket(ticketId, slotNumber, testCar, testTime);
        
        // Then
        assertEquals(ticketId, ticket.getTicketId());
        assertEquals(slotNumber, ticket.getSlotNumber());
        assertEquals(testCar, ticket.getCar());
        assertEquals(testTime, ticket.getIssueTime());
    }
    
    @Test
    @DisplayName("Should trim whitespace from ticket ID")
    void shouldTrimWhitespaceFromTicketId() {
        // Given
        String ticketId = "  TICKET_001  ";
        
        // When
        Ticket ticket = new Ticket(ticketId, 1, testCar, testTime);
        
        // Then
        assertEquals("TICKET_001", ticket.getTicketId());
    }
    
    @Test
    @DisplayName("Should throw exception for null ticket ID")
    void shouldThrowExceptionForNullTicketId() {
        // When & Then
        assertThrows(IllegalArgumentException.class, 
            () -> new Ticket(null, 1, testCar, testTime));
    }
    
    @Test
    @DisplayName("Should throw exception for empty ticket ID")
    void shouldThrowExceptionForEmptyTicketId() {
        // When & Then
        assertThrows(IllegalArgumentException.class, 
            () -> new Ticket("", 1, testCar, testTime));
        assertThrows(IllegalArgumentException.class, 
            () -> new Ticket("   ", 1, testCar, testTime));
    }
    
    @Test
    @DisplayName("Should throw exception for null car")
    void shouldThrowExceptionForNullCar() {
        // When & Then
        assertThrows(IllegalArgumentException.class, 
            () -> new Ticket("TICKET_001", 1, null, testTime));
    }
    
    @Test
    @DisplayName("Should throw exception for null issue time")
    void shouldThrowExceptionForNullIssueTime() {
        // When & Then
        assertThrows(IllegalArgumentException.class, 
            () -> new Ticket("TICKET_001", 1, testCar, null));
    }
    
    @Test
    @DisplayName("Should throw exception for invalid slot number")
    void shouldThrowExceptionForInvalidSlotNumber() {
        // When & Then
        assertThrows(IllegalArgumentException.class, 
            () -> new Ticket("TICKET_001", 0, testCar, testTime));
        assertThrows(IllegalArgumentException.class, 
            () -> new Ticket("TICKET_001", -1, testCar, testTime));
    }
    
    @Test
    @DisplayName("Should be equal when ticket IDs are same")
    void shouldBeEqualWhenTicketIdsAreSame() {
        // Given
        Ticket ticket1 = new Ticket("TICKET_001", 1, testCar, testTime);
        Ticket ticket2 = new Ticket("TICKET_001", 2, new Car("XYZ-789", "Blue"), testTime.plusHours(1));
        
        // When & Then
        assertEquals(ticket1, ticket2);
        assertEquals(ticket1.hashCode(), ticket2.hashCode());
    }
    
    @Test
    @DisplayName("Should not be equal when ticket IDs are different")
    void shouldNotBeEqualWhenTicketIdsAreDifferent() {
        // Given
        Ticket ticket1 = new Ticket("TICKET_001", 1, testCar, testTime);
        Ticket ticket2 = new Ticket("TICKET_002", 1, testCar, testTime);
        
        // When & Then
        assertNotEquals(ticket1, ticket2);
    }
    
    @Test
    @DisplayName("Should handle equals with null and different class")
    void shouldHandleEqualsWithNullAndDifferentClass() {
        // Given
        Ticket ticket = new Ticket("TICKET_001", 1, testCar, testTime);
        
        // When & Then
        assertNotEquals(ticket, null);
        assertNotEquals(ticket, "not a ticket");
        assertEquals(ticket, ticket); // reflexive
    }
    
    @Test
    @DisplayName("Should have meaningful toString representation")
    void shouldHaveMeaningfulToString() {
        // Given
        Ticket ticket = new Ticket("TICKET_001", 1, testCar, testTime);
        
        // When
        String toString = ticket.toString();
        
        // Then
        assertTrue(toString.contains("TICKET_001"));
        assertTrue(toString.contains("1"));
        assertTrue(toString.contains("Ticket"));
    }
}