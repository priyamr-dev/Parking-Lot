package com.parkinglot.model;

/**
 * Represents a parking slot in the parking lot.
 */
public class ParkingSlot {
    private final int slotNumber;
    private Car parkedCar;
    private boolean isOccupied;
    
    /**
     * Creates a new ParkingSlot instance.
     * 
     * @param slotNumber the slot number (must be positive)
     * @throws IllegalArgumentException if slot number is not positive
     */
    public ParkingSlot(int slotNumber) {
        if (slotNumber <= 0) {
            throw new IllegalArgumentException("Slot number must be positive");
        }
        this.slotNumber = slotNumber;
        this.isOccupied = false;
        this.parkedCar = null;
    }
    
    /**
     * Parks a car in this slot.
     * 
     * @param car the car to park
     * @throws IllegalStateException if the slot is already occupied
     * @throws IllegalArgumentException if car is null
     */
    public void parkCar(Car car) {
        if (car == null) {
            throw new IllegalArgumentException("Car cannot be null");
        }
        if (isOccupied) {
            throw new IllegalStateException("Slot " + slotNumber + " is already occupied");
        }
        
        this.parkedCar = car;
        this.isOccupied = true;
    }
    
    /**
     * Removes the car from this slot.
     * 
     * @return the car that was parked, or null if slot was empty
     */
    public Car removeCar() {
        Car removedCar = this.parkedCar;
        this.parkedCar = null;
        this.isOccupied = false;
        return removedCar;
    }
    
    /**
     * Gets the slot number.
     * 
     * @return the slot number
     */
    public int getSlotNumber() {
        return slotNumber;
    }
    
    /**
     * Gets the parked car.
     * 
     * @return the parked car, or null if slot is empty
     */
    public Car getParkedCar() {
        return parkedCar;
    }
    
    /**
     * Checks if the slot is occupied.
     * 
     * @return true if occupied, false otherwise
     */
    public boolean isOccupied() {
        return isOccupied;
    }
    
    @Override
    public String toString() {
        return "ParkingSlot{" +
                "slotNumber=" + slotNumber +
                ", isOccupied=" + isOccupied +
                ", parkedCar=" + parkedCar +
                '}';
    }
}