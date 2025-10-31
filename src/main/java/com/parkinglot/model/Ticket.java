package com.parkinglot.model;

import java.time.LocalDateTime;

/**
 * Represents a parking ticket issued to a customer.
 */
public class Ticket {
    private final String ticketId;
    private final int slotNumber;
    private final Car car;
    private final LocalDateTime issueTime;
    
    /**
     * Creates a new Ticket instance.
     * 
     * @param ticketId unique identifier for the ticket
     * @param slotNumber the allocated slot number
     * @param car the car for which ticket is issued
     * @param issueTime the time when ticket was issued
     */
    public Ticket(String ticketId, int slotNumber, Car car, LocalDateTime issueTime) {
        if (ticketId == null || ticketId.trim().isEmpty()) {
            throw new IllegalArgumentException("Ticket ID cannot be null or empty");
        }
        if (car == null) {
            throw new IllegalArgumentException("Car cannot be null");
        }
        if (issueTime == null) {
            throw new IllegalArgumentException("Issue time cannot be null");
        }
        if (slotNumber <= 0) {
            throw new IllegalArgumentException("Slot number must be positive");
        }
        
        this.ticketId = ticketId.trim();
        this.slotNumber = slotNumber;
        this.car = car;
        this.issueTime = issueTime;
    }
    
    /**
     * Gets the ticket ID.
     * 
     * @return the ticket ID
     */
    public String getTicketId() {
        return ticketId;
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
     * Gets the car associated with this ticket.
     * 
     * @return the car
     */
    public Car getCar() {
        return car;
    }
    
    /**
     * Gets the issue time of the ticket.
     * 
     * @return the issue time
     */
    public LocalDateTime getIssueTime() {
        return issueTime;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Ticket ticket = (Ticket) obj;
        return ticketId.equals(ticket.ticketId);
    }
    
    @Override
    public int hashCode() {
        return ticketId.hashCode();
    }
    
    @Override
    public String toString() {
        return "Ticket{" +
                "ticketId='" + ticketId + '\'' +
                ", slotNumber=" + slotNumber +
                ", car=" + car +
                ", issueTime=" + issueTime +
                '}';
    }
}