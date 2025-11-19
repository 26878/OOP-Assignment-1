package id26878.q3;

public class TaxRecord extends Payment{
    private String receiptNo;
    private double totalTax;

    public TaxRecord(int id, String createdDate, String updatedDate,
                     String authorityName, String region, String email,
                     String categoryName, double rate, String code,
                     String tin, String taxpayerName, String address,
                     String employerName, String employerTIN, String contact,
                     String employeeName, double salary, String employeeTIN,
                     String declarationMonth, double totalIncome,
                     String assessmentDate, double assessedTax,
                     String paymentDate, double paymentAmount,
                     String receiptNo, double totalTax) {
        
        super(id, createdDate, updatedDate, authorityName, region, email,
              categoryName, rate, code, tin, taxpayerName, address,
              employerName, employerTIN, contact,
              employeeName, salary, employeeTIN,
              declarationMonth, totalIncome,
              assessmentDate, assessedTax,
              paymentDate, paymentAmount);
        
        this.receiptNo = receiptNo;
        this.totalTax = totalTax;
    }

    public double computeTax() {
        double salary = getSalary();
        double rate = getRate();
        double credits = getTaxCredits();
        
        double grossTax = salary * rate;
        double netPayableTax = grossTax - credits;
        
        // Tax cannot be negative
        return Math.max(0, netPayableTax);
    }
    
    public void generateReport() {
        String studentId = "26878";
        double taxDue = computeTax();
        
        System.out.println("==============================================");
        System.out.println("  TAX ADMINISTRATION SYSTEM REPORT");
        System.out.println("  Generated for: " + getTaxpayerName() + " (ID: " + studentId + ")");
        System.out.println("==============================================");
        
        System.out.println("--- TAXPAYER & EMPLOYMENT INFO ---");
        System.out.println("  Taxpayer Name:  " + getTaxpayerName());
        System.out.println("  Taxpayer TIN:   " + getTin());
        System.out.println("  Employer:       " + getEmployerName());
        System.out.println("  Declared Income: " + String.format("Rwf %,.2f", getTotalIncome()));
        System.out.println("  Salary (Base):  " + String.format("Rwf %,.2f", getSalary()));
        
        System.out.println("\n--- TAX CALCULATION ---");
        System.out.println("  Tax Category:   " + getCategoryName());
        System.out.println("  Tax Rate:       " + String.format("%.2f%%", getRate() * 100));
        System.out.println("  Tax Credits:    " + String.format("Rwf %,.2f", getTaxCredits()));
        System.out.printf("  **TAX PAYABLE:** Rwf %,.2f%n", taxDue);
        
        System.out.println("\n--- PAYMENT RECORD ---");
        System.out.println("  Receipt No:     " + receiptNo);
        System.out.println("  Payment Date:   " + getPaymentDate());
        System.out.println("  Payment Amount: " + String.format("Rwf %,.2f", getPaymentAmount()));
        System.out.println("==============================================");
    }
    
}
