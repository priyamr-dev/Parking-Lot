package com.parkinglot.model;

/**
 * Represents a car with registration number and color.
 */
public class Car {
    private final String registrationNumber;
    private final String color;
    
    /**
     * Creates a new Car instance.
     * 
     * @param registrationNumber the registration number of the car
     * @param color the color of the car
     * @throws IllegalArgumentException if registration number or color is null or empty
     */
    public Car(String registrationNumber, String color) {
        if (registrationNumber == null || registrationNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Registration number cannot be null or empty");
        }
        if (color == null || color.trim().isEmpty()) {
            throw new IllegalArgumentException("Color cannot be null or empty");
        }
        
        this.registrationNumber = registrationNumber.trim();
        this.color = color.trim();
    }
    
    /**
     * Gets the registration number of the car.
     * 
     * @return the registration number
     */
    public String getRegistrationNumber() {
        return registrationNumber;
    }
    
    /**
     * Gets the color of the car.
     * 
     * @return the color
     */
    public String getColor() {
        return color;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Car car = (Car) obj;
        return registrationNumber.equals(car.registrationNumber);
    }
    
    @Override
    public int hashCode() {
        return registrationNumber.hashCode();
    }
    
    @Override
    public String toString() {
        return "Car{" +
                "registrationNumber='" + registrationNumber + '\'' +
                ", color='" + color + '\'' +
                '}';
    }
}