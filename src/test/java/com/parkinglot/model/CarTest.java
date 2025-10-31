package com.parkinglot.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Car class.
 */
@DisplayName("Car Tests")
class CarTest {
    
    @Test
    @DisplayName("Should create car with valid registration and color")
    void shouldCreateCarWithValidDetails() {
        // Given
        String registrationNumber = "ABC-123";
        String color = "Red";
        
        // When
        Car car = new Car(registrationNumber, color);
        
        // Then
        assertEquals(registrationNumber, car.getRegistrationNumber());
        assertEquals(color, car.getColor());
    }
    
    @Test
    @DisplayName("Should trim whitespace from registration and color")
    void shouldTrimWhitespace() {
        // Given
        String registrationNumber = "  ABC-123  ";
        String color = "  Red  ";
        
        // When
        Car car = new Car(registrationNumber, color);
        
        // Then
        assertEquals("ABC-123", car.getRegistrationNumber());
        assertEquals("Red", car.getColor());
    }
    
    @ParameterizedTest
    @ValueSource(strings = {"", "   ", "\t", "\n"})
    @DisplayName("Should throw exception for invalid registration numbers")
    void shouldThrowExceptionForInvalidRegistration(String invalidRegistration) {
        // When & Then
        assertThrows(IllegalArgumentException.class, 
            () -> new Car(invalidRegistration, "Red"));
    }
    
    @Test
    @DisplayName("Should throw exception for null registration number")
    void shouldThrowExceptionForNullRegistration() {
        // When & Then
        assertThrows(IllegalArgumentException.class, 
            () -> new Car(null, "Red"));
    }
    
    @ParameterizedTest
    @ValueSource(strings = {"", "   ", "\t", "\n"})
    @DisplayName("Should throw exception for invalid colors")
    void shouldThrowExceptionForInvalidColor(String invalidColor) {
        // When & Then
        assertThrows(IllegalArgumentException.class, 
            () -> new Car("ABC-123", invalidColor));
    }
    
    @Test
    @DisplayName("Should throw exception for null color")
    void shouldThrowExceptionForNullColor() {
        // When & Then
        assertThrows(IllegalArgumentException.class, 
            () -> new Car("ABC-123", null));
    }
    
    @Test
    @DisplayName("Should be equal when registration numbers are same")
    void shouldBeEqualWhenRegistrationNumbersAreSame() {
        // Given
        Car car1 = new Car("ABC-123", "Red");
        Car car2 = new Car("ABC-123", "Blue");
        
        // When & Then
        assertEquals(car1, car2);
        assertEquals(car1.hashCode(), car2.hashCode());
    }
    
    @Test
    @DisplayName("Should not be equal when registration numbers are different")
    void shouldNotBeEqualWhenRegistrationNumbersAreDifferent() {
        // Given
        Car car1 = new Car("ABC-123", "Red");
        Car car2 = new Car("XYZ-789", "Red");
        
        // When & Then
        assertNotEquals(car1, car2);
    }
    
    @Test
    @DisplayName("Should handle equals with null and different class")
    void shouldHandleEqualsWithNullAndDifferentClass() {
        // Given
        Car car = new Car("ABC-123", "Red");
        
        // When & Then
        assertNotEquals(car, null);
        assertNotEquals(car, "not a car");
        assertEquals(car, car); // reflexive
    }
    
    @Test
    @DisplayName("Should have meaningful toString representation")
    void shouldHaveMeaningfulToString() {
        // Given
        Car car = new Car("ABC-123", "Red");
        
        // When
        String toString = car.toString();
        
        // Then
        assertTrue(toString.contains("ABC-123"));
        assertTrue(toString.contains("Red"));
        assertTrue(toString.contains("Car"));
    }
}