package com.parkinglot.service;

import com.parkinglot.model.Car;
import com.parkinglot.model.ParkingSlot;
import com.parkinglot.model.Ticket;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Main parking lot management service that handles parking operations.
 */
public class ParkingLotService {
    private final int capacity;
    private final List<ParkingSlot> slots;
    private final Map<String, Ticket> activeTickets;
    private int ticketCounter;
    
    /**
     * Creates a new ParkingLotService with specified capacity.
     * 
     * @param capacity the maximum number of cars that can be parked
     * @throws IllegalArgumentException if capacity is not positive
     */
    public ParkingLotService(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        
        this.capacity = capacity;
        this.slots = new ArrayList<>();
        this.activeTickets = new HashMap<>();
        this.ticketCounter = 0;
        
        // Initialize parking slots
        for (int i = 1; i <= capacity; i++) {
            slots.add(new ParkingSlot(i));
        }
    }
    
    /**
     * Parks a car and issues a ticket.
     * 
     * @param car the car to park
     * @return the issued ticket
     * @throws IllegalArgumentException if car is null
     * @throws IllegalStateException if parking lot is full
     */
    public Ticket parkCar(Car car) {
        if (car == null) {
            throw new IllegalArgumentException("Car cannot be null");
        }
        
        // Check if car is already parked
        if (isCarAlreadyParked(car.getRegistrationNumber())) {
            throw new IllegalStateException("Car with registration " + car.getRegistrationNumber() + " is already parked");
        }
        
        // Find the nearest available slot
        ParkingSlot availableSlot = findNearestAvailableSlot();
        if (availableSlot == null) {
            throw new IllegalStateException("Parking lot is full");
        }
        
        // Park the car
        availableSlot.parkCar(car);
        
        // Generate ticket
        String ticketId = generateTicketId();
        Ticket ticket = new Ticket(ticketId, availableSlot.getSlotNumber(), car, LocalDateTime.now());
        activeTickets.put(ticketId, ticket);
        
        return ticket;
    }
    
    /**
     * Processes car exit using the ticket.
     * 
     * @param ticketId the ticket ID
     * @return the car that exited
     * @throws IllegalArgumentException if ticket ID is null or invalid
     */
    public Car exitCar(String ticketId) {
        if (ticketId == null || ticketId.trim().isEmpty()) {
            throw new IllegalArgumentException("Ticket ID cannot be null or empty");
        }
        
        Ticket ticket = activeTickets.get(ticketId.trim());
        if (ticket == null) {
            throw new IllegalArgumentException("Invalid ticket ID: " + ticketId);
        }
        
        // Find the slot and remove the car
        ParkingSlot slot = slots.get(ticket.getSlotNumber() - 1);
        Car exitedCar = slot.removeCar();
        
        // Remove the ticket from active tickets
        activeTickets.remove(ticketId);
        
        return exitedCar;
    }
    
    /**
     * Finds all registration numbers of cars with the specified color.
     * 
     * @param color the color to search for
     * @return list of registration numbers
     */
    public List<String> getRegistrationNumbersByColor(String color) {
        if (color == null || color.trim().isEmpty()) {
            return new ArrayList<>();
        }
        
        return activeTickets.values().stream()
                .map(Ticket::getCar)
                .filter(car -> car.getColor().equalsIgnoreCase(color.trim()))
                .map(Car::getRegistrationNumber)
                .collect(Collectors.toList());
    }
    
    /**
     * Finds the slot number where a car with given registration number is parked.
     * 
     * @param registrationNumber the registration number to search for
     * @return the slot number, or -1 if not found
     */
    public int getSlotByRegistrationNumber(String registrationNumber) {
        if (registrationNumber == null || registrationNumber.trim().isEmpty()) {
            return -1;
        }
        
        return activeTickets.values().stream()
                .filter(ticket -> ticket.getCar().getRegistrationNumber().equalsIgnoreCase(registrationNumber.trim()))
                .mapToInt(Ticket::getSlotNumber)
                .findFirst()
                .orElse(-1);
    }
    
    /**
     * Finds all slot numbers where cars of the specified color are parked.
     * 
     * @param color the color to search for
     * @return list of slot numbers
     */
    public List<Integer> getSlotsByColor(String color) {
        if (color == null || color.trim().isEmpty()) {
            return new ArrayList<>();
        }
        
        return activeTickets.values().stream()
                .filter(ticket -> ticket.getCar().getColor().equalsIgnoreCase(color.trim()))
                .map(Ticket::getSlotNumber)
                .sorted()
                .collect(Collectors.toList());
    }
    
    /**
     * Gets the current status of the parking lot.
     * 
     * @return map of slot number to car (for occupied slots only)
     */
    public Map<Integer, Car> getParkingLotStatus() {
        return activeTickets.values().stream()
                .collect(Collectors.toMap(
                        Ticket::getSlotNumber,
                        Ticket::getCar,
                        (existing, replacement) -> existing,
                        TreeMap::new
                ));
    }
    
    /**
     * Gets the number of available slots.
     * 
     * @return number of available slots
     */
    public int getAvailableSlots() {
        return capacity - activeTickets.size();
    }
    
    /**
     * Checks if the parking lot is full.
     * 
     * @return true if full, false otherwise
     */
    public boolean isFull() {
        return activeTickets.size() >= capacity;
    }
    
    /**
     * Checks if the parking lot is empty.
     * 
     * @return true if empty, false otherwise
     */
    public boolean isEmpty() {
        return activeTickets.isEmpty();
    }
    
    protected ParkingSlot findNearestAvailableSlot() {
        return slots.stream()
                .filter(slot -> !slot.isOccupied())
                .findFirst()
                .orElse(null);
    }
    
    protected boolean isCarAlreadyParked(String registrationNumber) {
        return activeTickets.values().stream()
                .anyMatch(ticket -> ticket.getCar().getRegistrationNumber().equalsIgnoreCase(registrationNumber));
    }
    
    protected String generateTicketId() {
        return "TICKET_" + String.format("%06d", ++ticketCounter);
    }
    
    protected Map<String, Ticket> getActiveTickets() {
        return activeTickets;
    }
    
    protected int getCapacity() {
        return capacity;
    }
}