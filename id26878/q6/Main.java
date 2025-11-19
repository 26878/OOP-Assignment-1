package id26878.q6;

import java.util.Scanner;

public class Main {
    private static String getStringInput(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
    
    private static double getPositiveDouble(Scanner scanner, String prompt) {
        double value = -1;
        while (value < 0) {
            System.out.print(prompt);
            try {
                value = Double.parseDouble(scanner.nextLine());
                if (value < 0) throw new Exception();
            } catch (Exception e) {
                System.out.println("Error: Please enter a valid non-negative number.");
            }
        }
        return value;
    }
    
    private static int getIntInput(Scanner scanner, String prompt) {
        int value = -1;
        while (value < 1) {
            System.out.print(prompt);
            try {
                value = Integer.parseInt(scanner.nextLine());
                if (value < 1) throw new Exception();
            } catch (Exception e) {
                System.out.println("Error: Please enter a valid positive integer.");
            }
        }
        return value;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String studentId = "26878";
        System.out.println("--- Payroll Management System (Ola Isaro " + studentId + ") ---");
        
        try {
            // --- Collect essential data using Scanner ---
            System.out.println("\n--- Employee Details ---");
            String fullName = getStringInput(scanner, "Enter Employee Full Name: ");
            int employeeID = getIntInput(scanner, "Enter Employee ID (e.g., 1000): ");
            double baseSalary = getPositiveDouble(scanner, "Enter Base Salary: ");
            boolean rssbRegistered = getStringInput(scanner, "Is employee RSSB Registered (true/false)? ").equalsIgnoreCase("true");

            System.out.println("\n--- Monthly Data ---");
            int month = getIntInput(scanner, "Enter Month (1-12): ");
            int year = getIntInput(scanner, "Enter Year (e.g., 2025): ");
            double transportAllowance = getPositiveDouble(scanner, "Enter Transport Allowance: ");
            double housingAllowance = getPositiveDouble(scanner, "Enter Housing Allowance: ");
            double loanDeduction = getPositiveDouble(scanner, "Enter Loan Deduction: ");
            double overtimeHours = getPositiveDouble(scanner, "Enter Overtime Hours Worked: ");
            double overtimeRate = getPositiveDouble(scanner, "Enter Overtime Rate per hour: ");
            double bonus = getPositiveDouble(scanner, "Enter Bonus amount: ");

            // Calculated values to satisfy constructor (PAYE tax is usually complex, here we use a placeholder based on gross income for demo)
            double calculatedBasicPay = baseSalary / 12.0; 
            double calculatedRssb = rssbRegistered ? calculatedBasicPay * 0.05 : 0.0;
            // Simple proxy for PAYE tax (e.g., 10% of (Basic + Allowances - RSSB))
            double calculatedGross = calculatedBasicPay + transportAllowance + housingAllowance + (overtimeHours * overtimeRate) + bonus;
            double taxableIncome = calculatedGross - calculatedRssb;
            double calculatedPayeTax = Math.max(0, taxableIncome * 0.10); // Simple 10% flat tax for example

            // --- Placeholder data to satisfy the 10-class constructor chain ---
            String dateNow = "20/11/2025";
            
            Payslip payslip = new Payslip(
                901, dateNow, dateNow, // Entity
                "TechCorp Ltd", "TCLRW", "12345678", "hr@techcorp.rw", // Organization
                "Finance", "FIN01", "Mr. Mutebi", // Department
                employeeID, fullName, "Accountant", baseSalary, rssbRegistered, // Employee
                month, year, "01/" + month + "/" + year, "30/" + month + "/" + year, // PayrollPeriod
                calculatedBasicPay, transportAllowance, housingAllowance, // SalaryStructure
                calculatedRssb, calculatedPayeTax, loanDeduction, // Deduction
                overtimeHours, overtimeRate, bonus, // Allowance
                "PS-" + month + year + "-" + employeeID, dateNow // Payslip
            );
            
            System.out.println("\n--- Generating Payslip ---");
            payslip.generatePayslip();
            
        } catch (IllegalArgumentException e) {
            System.out.println("\n!! ERROR: Validation Failed: " + e.getMessage() + " (Ola Isaro " + studentId + ")");
        } catch (IllegalStateException e) {
             System.out.println("\n!! ERROR: Calculation Error: " + e.getMessage() + " (Ola Isaro " + studentId + ")");
        } finally {
            scanner.close();
        }
    }
    
}
