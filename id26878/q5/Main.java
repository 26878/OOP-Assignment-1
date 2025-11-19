package id26878.q5;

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
    
    private static int getPositiveInt(Scanner scanner, String prompt, boolean zeroAllowed) {
        int value = -1;
        while (value < (zeroAllowed ? 0 : 1)) {
            System.out.print(prompt);
            try {
                value = Integer.parseInt(scanner.nextLine());
                if (value < (zeroAllowed ? 0 : 1)) throw new Exception();
            } catch (Exception e) {
                System.out.println("Error: Please enter a valid non-negative integer.");
            }
        }
        return value;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String studentId = "26878";
        System.out.println("--- Academic Attendance System (Ola Isaro " + studentId + ") ---");
        
        try {
            // --- Collect essential data using Scanner ---

            System.out.println("\n--- Student & Attendance Details ---");
            String studentName = getStringInput(scanner, "Enter Student Name: ");
            int totalPresent = getPositiveInt(scanner, "Enter Total Sessions Present: ", true);
            int totalAbsent = getPositiveInt(scanner, "Enter Total Sessions Absent: ", true);
            String latestStatus = getStringInput(scanner, "Enter Status for Latest Session (Present/Absent): ");
            String reason = getStringInput(scanner, "Enter Latest Leave Reason (or 'N/A'): ");
            boolean approved = getStringInput(scanner, "Was Latest Leave Approved (true/false)? ").equalsIgnoreCase("true");
            
            // --- Placeholder data to satisfy the 10-class constructor chain ---
            String dateNow = "20/11/2025";
            int stuId = 1005;
            int age = 20;

            AttendanceSummary summary = new AttendanceSummary(
                501, dateNow, dateNow, // Entity
                "University of Rwanda", "UR-KGL", "Kigali", // Institution
                "Computer Science", "Dr. Uwase", // Department
                "OOP", "CS301", 6.0, // Course
                "Dr. Kabera", "kabera@ur.ac.rw", "0788123456", // Instructor
                studentName, stuId, age, // Student
                dateNow, "Inheritance & Polymorphism", // ClassSession
                stuId, 10, latestStatus, // AttendanceRecord
                dateNow, reason, approved, // LeaveRequest
                dateNow, totalPresent, totalAbsent // AttendanceSummary
            );
            
            System.out.println("\n--- Generating Attendance Summary ---");
            summary.printReport();
            
        } catch (IllegalArgumentException e) {
            System.out.println("\n!! ERROR: Validation Failed: " + e.getMessage() + " (Ola Isaro " + studentId + ")");
        } finally {
            scanner.close();
        }
    }
    
}
