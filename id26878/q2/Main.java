package id26878.q2;

import java.util.Scanner;

public class Main {

    private static String getStringInput(Scanner scanner, String prompt) {
        String input;
        while (true) {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Error: Input cannot be empty. Please try again.");
        }
    }
    
    private static double getPositiveDouble(Scanner scanner, String prompt, boolean zeroAllowed) {
        double value = -1;
        while (value < (zeroAllowed ? 0 : 0.01)) {
            System.out.print(prompt);
            try {
                value = Double.parseDouble(scanner.nextLine());
                if (value < (zeroAllowed ? 0 : 0.01)) throw new Exception();
            } catch (Exception e) {
                System.out.println("Error: Please enter a valid positive number.");
            }
        }
        return value;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String studentId = "26878";
        System.out.println("--- Flight Booking System (Ola Isaro " + studentId + ") ---");
        
        try {
            // --- Collect essential data using Scanner ---

            System.out.println("\n--- Booking Details ---");
            String passengerName = getStringInput(scanner, "Enter Passenger Name: ");
            int age = (int)getPositiveDouble(scanner, "Enter Passenger Age (>0): ", false);
            String travelClass = getStringInput(scanner, "Enter Travel Class (Economy/Business/First): ");
            String bookingDate = getStringInput(scanner, "Enter Booking Date (DD/MM/YYYY): ");
            
            double baseFare = getPositiveDouble(scanner, "Enter Flight Base Fare (>0): ", false);

            // --- Placeholder data to satisfy the 10-class constructor chain ---
            String dateNow = "19/11/2025";
            double amountPaid = baseFare * 1.25; // Estimate for amountPaid (must be > 0)
            
            Ticket ticket = new Ticket(
                201, dateNow, dateNow, // Entity
                "JFK Airport", "JFK", "New York", // Airport
                "Air Rwanda", "RWD", "contact@rw.com", // Airline
                "RW402", "Kigali", "Dubai", baseFare, // Flight
                "John Smith", "PLT9001", 5, // Pilot
                "Jane Doe", "Flight Attendant", "Day", // CabinCrew
                passengerName, age, "FEMALE", "0788123456", // Passenger
                bookingDate, "14A", travelClass, // Booking
                dateNow, "Credit Card", amountPaid, // Payment
                "TKT-RW402-001", dateNow // Ticket
            );
            
            double finalFare = ticket.calculateFare();
            
            System.out.println("\n--- Generated Ticket Data (All Inserted Data) ---");
            System.out.println("Ticket Issued to: " + ticket.getPassengerName() + " (" + studentId + ")"); // Output Rule
            
            System.out.println("\n--- Final Fare Calculation ---");
            System.out.printf("  Base Fare:     Rwf %,.2f%n", ticket.getBaseFare());
            System.out.printf("  Total Tax:     Rwf %,.2f%n", ticket.getBaseFare() * ticket.getTaxRate());
            System.out.printf("  Total Discount:Rwf %,.2f%n", ticket.getBaseFare() * ticket.getDiscountRate());
            System.out.printf("  Travel Class:  %s%n", ticket.getTravelClass());
            System.out.printf("  **FINAL FARE:** Rwf %,.2f%n", finalFare);
            System.out.println("-------------------------------------------------");
            
        } catch (IllegalArgumentException e) {
            System.out.println("\n!! ERROR: Validation Failed: " + e.getMessage() + " (Ola Isaro " + studentId + ")");
        } finally {
            scanner.close();
        }
    }
}