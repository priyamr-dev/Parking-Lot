package com.parkinglot.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a floor in a multi-level parking facility.
 */
public class Floor {
    private final int floorNumber;
    private final String floorName;
    private final List<Zone> zones;
    private final int totalCapacity;
    
    /**
     * Creates a new Floor instance.
     * 
     * @param floorNumber the floor number (0 for ground, positive for upper floors, negative for basement)
     * @param floorName the display name for the floor
     * @param totalCapacity the maximum number of parking slots on this floor
     * @throws IllegalArgumentException if floorName is null/empty or capacity is not positive
     */
    public Floor(int floorNumber, String floorName, int totalCapacity) {
        if (floorName == null || floorName.trim().isEmpty()) {
            throw new IllegalArgumentException("Floor name cannot be null or empty");
        }
        if (totalCapacity <= 0) {
            throw new IllegalArgumentException("Total capacity must be positive");
        }
        
        this.floorNumber = floorNumber;
        this.floorName = floorName.trim();
        this.totalCapacity = totalCapacity;
        this.zones = new ArrayList<>();
    }
    
    /**
     * Adds a zone to this floor.
     * 
     * @param zone the zone to add
     * @throws IllegalArgumentException if zone is null
     */
    public void addZone(Zone zone) {
        if (zone == null) {
            throw new IllegalArgumentException("Zone cannot be null");
        }
        zones.add(zone);
    }
    
    /**
     * Gets the total number of available slots across all zones.
     * 
     * @return the number of available slots
     */
    public int getAvailableSlots() {
        return zones.stream()
                .mapToInt(Zone::getAvailableSlots)
                .sum();
    }
    
    /**
     * Gets the total number of occupied slots across all zones.
     * 
     * @return the number of occupied slots
     */
    public int getOccupiedSlots() {
        return zones.stream()
                .mapToInt(Zone::getOccupiedSlots)
                .sum();
    }
    
    /**
     * Gets the total number of slots configured on this floor.
     * 
     * @return the total configured slots
     */
    public int getTotalConfiguredSlots() {
        return zones.stream()
                .mapToInt(zone -> zone.getSlots().size())
                .sum();
    }
    
    // Getters
    public int getFloorNumber() {
        return floorNumber;
    }
    
    public String getFloorName() {
        return floorName;
    }
    
    public List<Zone> getZones() {
        return new ArrayList<>(zones);
    }
    
    public int getTotalCapacity() {
        return totalCapacity;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Floor floor = (Floor) obj;
        return floorNumber == floor.floorNumber;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(floorNumber);
    }
    
    @Override
    public String toString() {
        return "Floor{" +
                "floorNumber=" + floorNumber +
                ", floorName='" + floorName + '\'' +
                ", totalCapacity=" + totalCapacity +
                ", zones=" + zones.size() +
                ", available=" + getAvailableSlots() +
                ", occupied=" + getOccupiedSlots() +
                '}';
    }
}