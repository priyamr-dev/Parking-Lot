package com.parkinglot.service;

import com.parkinglot.model.*;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Multi-level parking lot management service that extends the basic parking functionality
 * with floor and zone management capabilities.
 */
public class MultiLevelParkingService extends ParkingLotService {
    private final List<Floor> floors;
    private final Map<String, Zone> zoneMap; // zoneId -> Zone mapping for quick lookup
    
    /**
     * Creates a new MultiLevelParkingService.
     * 
     * @param totalCapacity the total capacity across all floors
     * @throws IllegalArgumentException if capacity is not positive
     */
    public MultiLevelParkingService(int totalCapacity) {
        super(totalCapacity);
        this.floors = new ArrayList<>();
        this.zoneMap = new HashMap<>();
    }
    
    /**
     * Adds a floor to the multi-level parking facility.
     * 
     * @param floor the floor to add
     * @throws IllegalArgumentException if floor is null or already exists
     */
    public void addFloor(Floor floor) {
        if (floor == null) {
            throw new IllegalArgumentException("Floor cannot be null");
        }
        
        // Check if floor already exists
        boolean floorExists = floors.stream()
                .anyMatch(f -> f.getFloorNumber() == floor.getFloorNumber());
        if (floorExists) {
            throw new IllegalArgumentException("Floor " + floor.getFloorNumber() + " already exists");
        }
        
        floors.add(floor);
        
        // Add all zones from this floor to the zone map
        for (Zone zone : floor.getZones()) {
            String zoneKey = generateZoneKey(floor.getFloorNumber(), zone.getZoneId());
            zoneMap.put(zoneKey, zone);
        }
    }
    
    /**
     * Adds a zone to an existing floor.
     * 
     * @param floorNumber the floor number
     * @param zone the zone to add
     * @throws IllegalArgumentException if floor doesn't exist or zone is null
     */
    public void addZone(int floorNumber, Zone zone) {
        if (zone == null) {
            throw new IllegalArgumentException("Zone cannot be null");
        }
        
        Floor floor = getFloorByNumber(floorNumber);
        if (floor == null) {
            throw new IllegalArgumentException("Floor " + floorNumber + " does not exist");
        }
        
        floor.addZone(zone);
        String zoneKey = generateZoneKey(floorNumber, zone.getZoneId());
        zoneMap.put(zoneKey, zone);
    }
    
    /**
     * Parks a car using multi-level allocation logic.
     * 
     * @param car the car to park
     * @return the issued ticket
     * @throws IllegalArgumentException if car is null
     * @throws IllegalStateException if parking lot is full
     */
    @Override
    public Ticket parkCar(Car car) {
        if (car == null) {
            throw new IllegalArgumentException("Car cannot be null");
        }
        
        // Check if car is already parked (including multi-level slots)
        if (isCarAlreadyParked(car.getRegistrationNumber())) {
            throw new IllegalStateException("Car with registration " + car.getRegistrationNumber() + " is already parked");
        }
        
        // Try multi-level allocation first
        ParkingSlot availableSlot = findBestAvailableSlot();
        
        // Fall back to legacy single-level allocation if no multi-level slots available
        if (availableSlot == null) {
            availableSlot = findNearestAvailableSlot();
        }
        
        if (availableSlot == null) {
            throw new IllegalStateException("Parking lot is full");
        }
        
        // Park the car
        availableSlot.parkCar(car);
        
        // Generate ticket
        String ticketId = generateTicketId();
        Ticket ticket = new Ticket(ticketId, availableSlot.getSlotNumber(), car, LocalDateTime.now());
        getActiveTickets().put(ticketId, ticket);
        
        return ticket;
    }
    
    /**
     * Finds the best available slot using multi-level allocation strategy.
     * Priority: Ground floor standard zones -> Higher floors -> VIP zones (if no standard available)
     * 
     * @return the best available slot, or null if none available
     */
    public ParkingSlot findBestAvailableSlot() {
        // Sort floors by preference (ground floor first, then ascending)
        List<Floor> sortedFloors = floors.stream()
                .sorted(Comparator.comparingInt(Floor::getFloorNumber))
                .collect(Collectors.toList());
        
        // First, try to find standard zone slots
        for (Floor floor : sortedFloors) {
            ParkingSlot slot = findAvailableSlotInZoneType(floor, ZoneType.STANDARD);
            if (slot != null) {
                return slot;
            }
        }
        
        // If no standard slots available, try VIP zones
        for (Floor floor : sortedFloors) {
            ParkingSlot slot = findAvailableSlotInZoneType(floor, ZoneType.VIP);
            if (slot != null) {
                return slot;
            }
        }
        
        return null;
    }
    
    /**
     * Finds an available slot in zones of a specific type on a given floor.
     * 
     * @param floor the floor to search
     * @param zoneType the type of zones to search
     * @return the first available slot found, or null if none available
     */
    private ParkingSlot findAvailableSlotInZoneType(Floor floor, ZoneType zoneType) {
        return floor.getZones().stream()
                .filter(zone -> zone.getType() == zoneType)
                .map(Zone::findAvailableSlot)
                .filter(Objects::nonNull)
                .findFirst()
                .orElse(null);
    }
    
    /**
     * Gets all available floors.
     * 
     * @return list of floors with available capacity
     */
    public List<Floor> getAvailableFloors() {
        return floors.stream()
                .filter(floor -> floor.getAvailableSlots() > 0)
                .collect(Collectors.toList());
    }
    
    /**
     * Finds the optimal floor based on availability and floor preference.
     * 
     * @return the optimal floor, or null if no floors have availability
     */
    public Floor findOptimalFloor() {
        return floors.stream()
                .filter(floor -> floor.getAvailableSlots() > 0)
                .min(Comparator.comparingInt(Floor::getFloorNumber))
                .orElse(null);
    }
    
    /**
     * Finds the optimal zone on a given floor.
     * 
     * @param floor the floor to search
     * @return the optimal zone, or null if no zones have availability
     */
    public Zone findOptimalZone(Floor floor) {
        if (floor == null) {
            return null;
        }
        
        // Prefer standard zones over VIP zones
        return floor.getZones().stream()
                .filter(zone -> zone.getAvailableSlots() > 0)
                .min(Comparator.comparing(Zone::getType))
                .orElse(null);
    }
    
    /**
     * Gets the total building capacity across all floors.
     * 
     * @return the total capacity
     */
    public int getTotalBuildingCapacity() {
        int multiLevelCapacity = floors.stream()
                .mapToInt(Floor::getTotalCapacity)
                .sum();
        
        // Only add legacy capacity if no multi-level floors are configured
        if (floors.isEmpty()) {
            return multiLevelCapacity + getCapacity();
        } else {
            // For multi-level mode, only count configured multi-level capacity
            return multiLevelCapacity;
        }
    }
    
    /**
     * Gets the total available capacity across all levels.
     * 
     * @return the available capacity
     */
    public int getTotalAvailableCapacity() {
        int multiLevelAvailable = floors.stream()
                .mapToInt(Floor::getAvailableSlots)
                .sum();
        
        // Only add legacy capacity if no multi-level floors are configured
        // or count only truly available legacy slots (those not in multi-level zones)
        if (floors.isEmpty()) {
            return multiLevelAvailable + getAvailableSlots();
        } else {
            // For multi-level mode, only count configured multi-level slots
            // Legacy slots from parent constructor are not used in multi-level mode
            return multiLevelAvailable;
        }
    }
    
    /**
     * Gets capacity breakdown by floor.
     * 
     * @return map of floor to available capacity
     */
    public Map<Floor, Integer> getCapacityByFloor() {
        return floors.stream()
                .collect(Collectors.toMap(
                        floor -> floor,
                        Floor::getAvailableSlots
                ));
    }
    
    /**
     * Gets capacity breakdown by zone.
     * 
     * @return map of zone to available capacity
     */
    public Map<Zone, Integer> getCapacityByZone() {
        return floors.stream()
                .flatMap(floor -> floor.getZones().stream())
                .collect(Collectors.toMap(
                        zone -> zone,
                        Zone::getAvailableSlots
                ));
    }
    
    /**
     * Finds available slots on a specific floor.
     * 
     * @param floorNumber the floor number
     * @return list of available slots on the floor
     */
    public List<ParkingSlot> findAvailableSlotsByFloor(int floorNumber) {
        Floor floor = getFloorByNumber(floorNumber);
        if (floor == null) {
            return new ArrayList<>();
        }
        
        return floor.getZones().stream()
                .flatMap(zone -> zone.getAvailableSlotsList().stream())
                .collect(Collectors.toList());
    }
    
    /**
     * Finds available slots in a specific zone.
     * 
     * @param floorNumber the floor number
     * @param zoneId the zone identifier
     * @return list of available slots in the zone
     */
    public List<ParkingSlot> findAvailableSlotsByZone(int floorNumber, String zoneId) {
        String zoneKey = generateZoneKey(floorNumber, zoneId);
        Zone zone = zoneMap.get(zoneKey);
        
        if (zone == null) {
            return new ArrayList<>();
        }
        
        return zone.getAvailableSlotsList();
    }
    
    /**
     * Gets a floor by its number.
     * 
     * @param floorNumber the floor number
     * @return the floor, or null if not found
     */
    public Floor getFloorByNumber(int floorNumber) {
        return floors.stream()
                .filter(floor -> floor.getFloorNumber() == floorNumber)
                .findFirst()
                .orElse(null);
    }
    
    /**
     * Gets a zone by floor number and zone ID.
     * 
     * @param floorNumber the floor number
     * @param zoneId the zone identifier
     * @return the zone, or null if not found
     */
    public Zone getZone(int floorNumber, String zoneId) {
        String zoneKey = generateZoneKey(floorNumber, zoneId);
        return zoneMap.get(zoneKey);
    }
    
    /**
     * Gets all floors in the parking facility.
     * 
     * @return list of all floors
     */
    public List<Floor> getAllFloors() {
        return new ArrayList<>(floors);
    }
    
    /**
     * Generates a unique key for zone mapping.
     * 
     * @param floorNumber the floor number
     * @param zoneId the zone identifier
     * @return the unique zone key
     */
    private String generateZoneKey(int floorNumber, String zoneId) {
        return floorNumber + "_" + zoneId;
    }
}