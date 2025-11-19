package id26878.q1;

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
    
    private static int getPositiveInteger(Scanner scanner, String prompt, boolean zeroAllowed) {
        int value = -1;
        while (value < (zeroAllowed ? 0 : 1)) {
            System.out.print(prompt);
            try {
                value = Integer.parseInt(scanner.nextLine());
                if (value < (zeroAllowed ? 0 : 1)) throw new Exception();
            } catch (Exception e) {
                System.out.println("Error: Please enter a " + (zeroAllowed ? "non-negative" : "positive") + " integer.");
            }
        }
        return value;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String studentId = "26878";
        System.out.println("--- Stock Management System (Ola Isaro " + studentId + ") ---");
        
        try {
        

            System.out.println("\n--- Product Details ---");
            String productName = getStringInput(scanner, "Enter Product Name: ");
            double unitPrice = getPositiveInteger(scanner, "Enter Unit Price (>0): ", false); // Using int for simplification
            
            System.out.println("\n--- Stock and Transaction Details ---");
            int initialQty = getPositiveInteger(scanner, "Enter Initial Quantity Available (>=0): ", true);
            int purchasedQty = getPositiveInteger(scanner, "Enter Last Purchased Quantity (>0): ", false);
            int soldQty = getPositiveInteger(scanner, "Enter Last Sold Quantity (>0): ", false);
            
            String purchaseDate = getStringInput(scanner, "Enter Purchase Date (DD/MM/YYYY): ");
            String saleDate = getStringInput(scanner, "Enter Sale Date (DD/MM/YYYY): ");
            String customerName = getStringInput(scanner, "Enter Last Customer Name: ");
            
        
            String dateNow = "19/11/2025";
            int reorderLvl = 10;
            
            StockReport report = new StockReport(
                101, dateNow, dateNow, // Entity
                "Main Warehouse", "Kigali", "0781234567", // Warehouse
                "Electronics", "ELEC", // Category
                "Tech Supplies Ltd", "supplies@tech.com", "0787654321", // Supplier
                productName, unitPrice, 50, // Product
                // Calculate current quantity after transactions for StockItem: Initial + Purchased - Sold
                initialQty + purchasedQty - soldQty, 
                reorderLvl, // StockItem (Current Stock)
                purchaseDate, purchasedQty, "Tech Supplies Ltd", // Purchase
                saleDate, soldQty, customerName, // Sale
                dateNow, "Stock is healthy for the moment." // StockReport
            );
            
            System.out.println("\n--- Generated Stock Data (All Inserted Data) ---");
    
            System.out.println(report.toString() + " (" + studentId + ")");
            
            System.out.println("\n--- Running Final Report ---");
            report.generateReport();
            
        } catch (IllegalArgumentException e) {
            System.out.println("\n!! ERROR: Validation Failed: " + e.getMessage() + " (" + studentId + ")");
        } finally {
            scanner.close();
        }
    }
    
}
