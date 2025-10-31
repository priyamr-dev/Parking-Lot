package com.parkinglot;

import com.parkinglot.model.Car;
import com.parkinglot.model.Ticket;
import com.parkinglot.service.ParkingLotService;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * Main application class for the Parking Lot Management System.
 */
public class ParkingLotApplication {
    private static final Scanner scanner = new Scanner(System.in);
    private static ParkingLotService parkingLotService;
    
    public static void main(String[] args) {
        System.out.println("=== Parking Lot Management System ===");
        
        // Initialize parking lot
        System.out.print("Enter parking lot capacity: ");
        int capacity = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        parkingLotService = new ParkingLotService(capacity);
        System.out.println("Parking lot created with capacity: " + capacity);
        
        // Main menu loop
        while (true) {
            showMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            try {
                switch (choice) {
                    case 1:
                        parkCar();
                        break;
                    case 2:
                        exitCar();
                        break;
                    case 3:
                        findCarsByColor();
                        break;
                    case 4:
                        findSlotByRegistration();
                        break;
                    case 5:
                        findSlotsByColor();
                        break;
                    case 6:
                        showParkingStatus();
                        break;
                    case 7:
                        System.out.println("Thank you for using Parking Lot Management System!");
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Invalid choice! Please try again.");
                }
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
            }
            
            System.out.println();
        }
    }
    
    private static void showMenu() {
        System.out.println("\n=== Menu ===");
        System.out.println("1. Park a car");
        System.out.println("2. Exit a car");
        System.out.println("3. Find cars by color");
        System.out.println("4. Find slot by registration number");
        System.out.println("5. Find slots by color");
        System.out.println("6. Show parking status");
        System.out.println("7. Exit");
        System.out.print("Enter your choice: ");
    }
    
    private static void parkCar() {
        System.out.print("Enter car registration number: ");
        String registrationNumber = scanner.nextLine();
        
        System.out.print("Enter car color: ");
        String color = scanner.nextLine();
        
        Car car = new Car(registrationNumber, color);
        Ticket ticket = parkingLotService.parkCar(car);
        
        System.out.println("Car parked successfully!");
        System.out.println("Ticket ID: " + ticket.getTicketId());
        System.out.println("Slot Number: " + ticket.getSlotNumber());
        System.out.println("Issue Time: " + ticket.getIssueTime());
    }
    
    private static void exitCar() {
        System.out.print("Enter ticket ID: ");
        String ticketId = scanner.nextLine();
        
        Car exitedCar = parkingLotService.exitCar(ticketId);
        
        System.out.println("Car exited successfully!");
        System.out.println("Registration Number: " + exitedCar.getRegistrationNumber());
        System.out.println("Color: " + exitedCar.getColor());
    }
    
    private static void findCarsByColor() {
        System.out.print("Enter color to search: ");
        String color = scanner.nextLine();
        
        List<String> registrationNumbers = parkingLotService.getRegistrationNumbersByColor(color);
        
        if (registrationNumbers.isEmpty()) {
            System.out.println("No cars found with color: " + color);
        } else {
            System.out.println("Cars with color " + color + ":");
            registrationNumbers.forEach(System.out::println);
        }
    }
    
    private static void findSlotByRegistration() {
        System.out.print("Enter registration number: ");
        String registrationNumber = scanner.nextLine();
        
        int slotNumber = parkingLotService.getSlotByRegistrationNumber(registrationNumber);
        
        if (slotNumber == -1) {
            System.out.println("Car with registration " + registrationNumber + " not found");
        } else {
            System.out.println("Car with registration " + registrationNumber + " is in slot: " + slotNumber);
        }
    }
    
    private static void findSlotsByColor() {
        System.out.print("Enter color to search: ");
        String color = scanner.nextLine();
        
        List<Integer> slotNumbers = parkingLotService.getSlotsByColor(color);
        
        if (slotNumbers.isEmpty()) {
            System.out.println("No slots found with cars of color: " + color);
        } else {
            System.out.println("Slots with cars of color " + color + ":");
            slotNumbers.forEach(System.out::println);
        }
    }
    
    private static void showParkingStatus() {
        Map<Integer, Car> status = parkingLotService.getParkingLotStatus();
        
        if (status.isEmpty()) {
            System.out.println("Parking lot is empty");
        } else {
            System.out.println("Current parking status:");
            System.out.println("Slot\tRegistration\tColor");
            System.out.println("----\t------------\t-----");
            status.forEach((slot, car) -> 
                System.out.println(slot + "\t" + car.getRegistrationNumber() + "\t\t" + car.getColor())
            );
        }
        
        System.out.println("\nAvailable slots: " + parkingLotService.getAvailableSlots());
    }
}