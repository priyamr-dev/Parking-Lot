package com.parkinglot.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a zone within a floor of the parking facility.
 */
public class Zone {
    private final String zoneId;
    private final Floor floor;
    private final ZoneType type;
    private final List<ParkingSlot> slots;
    
    /**
     * Creates a new Zone instance.
     * 
     * @param zoneId the unique identifier for the zone (e.g., "A", "B1", "VIP1")
     * @param floor the floor this zone belongs to
     * @param type the type of zone
     * @throws IllegalArgumentException if any parameter is null or zoneId is empty
     */
    public Zone(String zoneId, Floor floor, ZoneType type) {
        if (zoneId == null || zoneId.trim().isEmpty()) {
            throw new IllegalArgumentException("Zone ID cannot be null or empty");
        }
        if (floor == null) {
            throw new IllegalArgumentException("Floor cannot be null");
        }
        if (type == null) {
            throw new IllegalArgumentException("Zone type cannot be null");
        }
        
        this.zoneId = zoneId.trim();
        this.floor = floor;
        this.type = type;
        this.slots = new ArrayList<>();
    }
    
    /**
     * Adds a parking slot to this zone.
     * 
     * @param slot the parking slot to add
     * @throws IllegalArgumentException if slot is null
     */
    public void addSlot(ParkingSlot slot) {
        if (slot == null) {
            throw new IllegalArgumentException("Parking slot cannot be null");
        }
        slots.add(slot);
    }
    
    /**
     * Gets the number of available slots in this zone.
     * 
     * @return the number of available slots
     */
    public int getAvailableSlots() {
        return (int) slots.stream().filter(slot -> !slot.isOccupied()).count();
    }
    
    /**
     * Gets the number of occupied slots in this zone.
     * 
     * @return the number of occupied slots
     */
    public int getOccupiedSlots() {
        return (int) slots.stream().filter(ParkingSlot::isOccupied).count();
    }
    
    /**
     * Finds the first available slot in this zone.
     * 
     * @return the first available slot, or null if none available
     */
    public ParkingSlot findAvailableSlot() {
        return slots.stream()
                .filter(slot -> !slot.isOccupied())
                .findFirst()
                .orElse(null);
    }
    
    /**
     * Gets all available slots in this zone.
     * 
     * @return list of available slots
     */
    public List<ParkingSlot> getAvailableSlotsList() {
        return slots.stream()
                .filter(slot -> !slot.isOccupied())
                .toList();
    }
    
    // Getters
    public String getZoneId() {
        return zoneId;
    }
    
    public Floor getFloor() {
        return floor;
    }
    
    public ZoneType getType() {
        return type;
    }
    
    public List<ParkingSlot> getSlots() {
        return new ArrayList<>(slots);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Zone zone = (Zone) obj;
        return Objects.equals(zoneId, zone.zoneId) && Objects.equals(floor, zone.floor);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(zoneId, floor);
    }
    
    @Override
    public String toString() {
        return "Zone{" +
                "zoneId='" + zoneId + '\'' +
                ", floor=" + floor.getFloorName() +
                ", type=" + type.getDisplayName() +
                ", slots=" + slots.size() +
                ", available=" + getAvailableSlots() +
                ", occupied=" + getOccupiedSlots() +
                '}';
    }
}