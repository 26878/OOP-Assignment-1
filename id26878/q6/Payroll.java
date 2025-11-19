package id26878.q6;

public class Payroll extends Allowance{
    
    private double grossSalary;
    private double totalDeductions;
    private double netSalary;

    public Payroll(int id, String createdDate, String updatedDate,
                   String orgName, String orgCode, String rssbNumber, String contactEmail,
                   String deptName, String deptCode, String managerName,
                   int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                   int month, int year, String startDate, String endDate,
                   double basicPay, double transportAllowance, double housingAllowance,
                   double rssbContribution, double payeTax, double loanDeduction,
                   double overtimeHours, double overtimeRate, double bonus) {
        
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail,
              deptName, deptCode, managerName,
              employeeID, fullName, position, baseSalary, rssbRegistered,
              month, year, startDate, endDate,
              basicPay, transportAllowance, housingAllowance,
              rssbContribution, payeTax, loanDeduction,
              overtimeHours, overtimeRate, bonus);
        
        // --- Calculate and Assign Values in Constructor ---
        this.grossSalary = calculateGrossSalary();
        this.totalDeductions = calculateTotalDeductions();
        this.netSalary = calculateNetSalary(this.grossSalary, this.totalDeductions);
        
        if (this.grossSalary < 0 || this.totalDeductions < 0) {
            throw new IllegalStateException("Calculated salaries/deductions must be non-negative.");
        }
    }

    /** Helper method for Gross Salary calculation */
    private double calculateGrossSalary() {
        // grossSalary = basicPay + totalAllowances
        return getBasicPay() + getTotalAllowances();
    }

    /** Helper method for Total Deductions calculation */
    private double calculateTotalDeductions() {
        // totalDeductions = rssbContribution + payeTax + loanDeduction
        return getRssbContribution() + getPayeTax() + getLoanDeduction();
    }
    
    /** Helper method for Net Salary calculation */
    private double calculateNetSalary(double gross, double deductions) {
        // netSalary = grossSalary - totalDeductions
        return gross - deductions;
    }

    // --- Public Accessor Methods (Getters) ---
    public double getGrossSalary() { return grossSalary; }
    public double getTotalDeductions() { return totalDeductions; }
    public double getNetSalary() { return netSalary; }

}
