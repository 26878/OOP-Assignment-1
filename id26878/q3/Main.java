package id26878.q3;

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
        System.out.println("--- Tax Administration System (Ola Isaro " + studentId + ") ---");
        
        try {
            // --- Collect essential data using Scanner ---

            System.out.println("\n--- Taxpayer & Salary Details ---");
            String taxpayerName = getStringInput(scanner, "Enter Taxpayer Name: ");
            String taxpayerTIN = getStringInput(scanner, "Enter Taxpayer TIN (9 digits): ");
            double monthlySalary = getPositiveDouble(scanner, "Enter Monthly Salary (>0): ", false);
            double totalIncome = getPositiveDouble(scanner, "Enter Total Declared Income (>=0): ", true);
            
            System.out.println("\n--- Payment Details ---");
            double paymentAmount = getPositiveDouble(scanner, "Enter Payment Amount (>0): ", false);
            String paymentDate = getStringInput(scanner, "Enter Payment Date (DD/MM/YYYY): ");

            // --- Placeholder data to satisfy the 10-class constructor chain ---
            String dateNow = "20/11/2025";
            double taxRate = 0.30;
            double assessedTax = monthlySalary * taxRate; // Estimate

            TaxRecord record = new TaxRecord(
                301, dateNow, dateNow, // Entity
                "RRA", "Kigali", "rra@gov.rw", // TaxAuthority
                "PAYE", taxRate, "PAYE01", // TaxCategory
                taxpayerTIN, taxpayerName, "Kigali", // Taxpayer
                "Tech Solutions Ltd", "987654321", "0788776655", // Employer
                taxpayerName, monthlySalary, taxpayerTIN, // Employee
                "October", totalIncome, // TaxDeclaration
                dateNow, assessedTax, // TaxAssessment
                paymentDate, paymentAmount, // Payment
                "RCT-1003", 0.0 // TaxRecord (totalTax will be computed)
            );
            
            System.out.println("\n--- Running Tax Record Report ---");
            record.generateReport();
            
        } catch (IllegalArgumentException e) {
            System.out.println("\n!! ERROR: Validation Failed: " + e.getMessage() + " (Ola Isaro " + studentId + ")");
        } finally {
            scanner.close();
        }
    }
    
}
