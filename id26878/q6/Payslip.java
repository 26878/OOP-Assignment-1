package id26878.q6;

public class Payslip extends Payroll{
    private String payslipNumber;
    private String issueDate;

    public Payslip(int id, String createdDate, String updatedDate,
                   String orgName, String orgCode, String rssbNumber, String contactEmail,
                   String deptName, String deptCode, String managerName,
                   int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                   int month, int year, String startDate, String endDate,
                   double basicPay, double transportAllowance, double housingAllowance,
                   double rssbContribution, double payeTax, double loanDeduction,
                   double overtimeHours, double overtimeRate, double bonus,
                   String payslipNumber, String issueDate) {
        
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail,
              deptName, deptCode, managerName,
              employeeID, fullName, position, baseSalary, rssbRegistered,
              month, year, startDate, endDate,
              basicPay, transportAllowance, housingAllowance,
              rssbContribution, payeTax, loanDeduction,
              overtimeHours, overtimeRate, bonus);
        
        this.payslipNumber = payslipNumber;
        this.issueDate = issueDate;
    }

    public void generatePayslip() {
        String studentId = "26878";
        
        System.out.println("\n==============================================");
        System.out.println("  PAYSLIP (ID: " + studentId + ") - " + getMonth() + "/" + getYear());
        System.out.println("  Payslip No: " + payslipNumber + " | Date: " + issueDate);
        System.out.println("==============================================");

        // Employee and Organization Details
        System.out.println("--- EMPLOYEE & ORGANIZATION ---");
        System.out.println("  Name:        " + getFullName());
        System.out.println("  Employee ID: " + getEmployeeID());
        System.out.println("  Position:    " + getPosition());
        System.out.println("  Department:  " + getDeptName());
        System.out.println("  Company:     " + getOrgName());
        System.out.println("  RSSB Reg:    " + (isRssbRegistered() ? "YES" : "NO"));
        System.out.println("  Period:      " + getStartDate() + " to " + getEndDate());
        System.out.println("----------------------------------------------");

        // Earnings
        System.out.println("--- EARNINGS ---");
        System.out.printf("  Basic Pay:             RWF %,.0f%n", getBasicPay());
        System.out.printf("  Transport Allowance:   RWF %,.0f%n", getTransportAllowance());
        System.out.printf("  Housing Allowance:     RWF %,.0f%n", getHousingAllowance());
        System.out.printf("  Overtime Pay (%.1f hrs): RWF %,.0f%n", getOvertimeHours(), calculateOvertimePay());
        System.out.printf("  Bonus:                 RWF %,.0f%n", getBonus());
        System.out.println("----------------------------------------------");
        System.out.printf("  **GROSS SALARY:** RWF %,.0f%n", getGrossSalary());
        System.out.println("----------------------------------------------");

        // Deductions
        System.out.println("--- DEDUCTIONS ---");
        System.out.printf("  RSSB Contribution (5%%): RWF %,.0f%n", getRssbContribution());
        System.out.printf("  PAYE Tax:              RWF %,.0f%n", getPayeTax());
        System.out.printf("  Loan Deduction:        RWF %,.0f%n", getLoanDeduction());
        System.out.println("----------------------------------------------");
        System.out.printf("  Total Deductions:      RWF %,.0f%n", getTotalDeductions());
        System.out.println("----------------------------------------------");

        // Net Pay
        System.out.printf("  **NET SALARY:** RWF %,.0f%n", getNetSalary());
        System.out.println("==============================================");
    }
    
}
