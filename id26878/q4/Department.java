package id26878.q4;

public class Department extends Organization{
    private String deptName;
    private String deptCode;

    public Department(int id, String createdDate, String updatedDate,
                      String orgName, String address, String contactEmail,
                      String deptName, String deptCode) {
        
        super(id, createdDate, updatedDate, orgName, address, contactEmail);
        
        if (deptCode == null || deptCode.length() < 3) {
            throw new IllegalArgumentException("Department code must be at least 3 alphanumeric characters.");
        }
        
        this.deptName = deptName;
        this.deptCode = deptCode;
    }
    
    public String getDeptName() { return deptName; }
    public String getDeptCode() { return deptCode; }
    
}
