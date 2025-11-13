package com.parkinglot.model;

/**
 * Represents a parking slot in the parking lot.
 */
public class ParkingSlot {
    private final int slotNumber;
    private final Zone zone;
    private Car parkedCar;
    private boolean isOccupied;
    
    /**
     * Creates a new ParkingSlot instance with zone reference.
     * 
     * @param slotNumber the slot number (must be positive)
     * @param zone the zone this slot belongs to
     * @throws IllegalArgumentException if slot number is not positive or zone is null
     */
    public ParkingSlot(int slotNumber, Zone zone) {
        if (slotNumber <= 0) {
            throw new IllegalArgumentException("Slot number must be positive");
        }
        if (zone == null) {
            throw new IllegalArgumentException("Zone cannot be null");
        }
        
        this.slotNumber = slotNumber;
        this.zone = zone;
        this.isOccupied = false;
        this.parkedCar = null;
    }
    
    /**
     * Creates a new ParkingSlot instance for backward compatibility (legacy single-level).
     * 
     * @param slotNumber the slot number (must be positive)
     * @throws IllegalArgumentException if slot number is not positive
     */
    public ParkingSlot(int slotNumber) {
        if (slotNumber <= 0) {
            throw new IllegalArgumentException("Slot number must be positive");
        }
        this.slotNumber = slotNumber;
        this.zone = null; // Legacy slot without zone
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
    
    /**
     * Gets the zone this slot belongs to.
     * 
     * @return the zone, or null for legacy single-level slots
     */
    public Zone getZone() {
        return zone;
    }
    
    @Override
    public String toString() {
        String zoneInfo = zone != null ? zone.getZoneId() + " (" + zone.getFloor().getFloorName() + ")" : "N/A";
        return "ParkingSlot{" +
                "slotNumber=" + slotNumber +
                ", zone=" + zoneInfo +
                ", isOccupied=" + isOccupied +
                ", parkedCar=" + parkedCar +
                '}';
    }
}