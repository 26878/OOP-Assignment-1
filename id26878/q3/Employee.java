package id26878.q3;

public class Employee extends Employer{
    private String employeeName;
    private double salary;
    private String employeeTIN;
    private double taxCredits = 50000.0;

    public Employee(int id, String createdDate, String updatedDate,
                    String authorityName, String region, String email,
                    String categoryName, double rate, String code,
                    String tin, String taxpayerName, String address,
                    String employerName, String employerTIN, String contact,
                    String employeeName, double salary, String employeeTIN) {
        
        super(id, createdDate, updatedDate, authorityName, region, email,
              categoryName, rate, code, tin, taxpayerName, address,
              employerName, employerTIN, contact);
        
        if (salary <= 0) {
            throw new IllegalArgumentException("Salary must be greater than 0.");
        }
        
        if (employeeTIN == null || !employeeTIN.matches("\\d{9}")) {
            throw new IllegalArgumentException("Employee TIN must be a valid 9-digit TIN.");
        }
        
        this.employeeName = employeeName;
        this.salary = salary;
        this.employeeTIN = employeeTIN;
    }
    
    public String getEmployeeName() { return employeeName; }
    public double getSalary() { return salary; }
    public String getEmployeeTIN() { return employeeTIN; }
    public double getTaxCredits() { return taxCredits; }
    
}
