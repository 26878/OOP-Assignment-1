package id26878.q3;

public class Employer extends TaxPayer{
    private String employerName;
    private String employerTIN;
    private String contact;

    public Employer(int id, String createdDate, String updatedDate,
                    String authorityName, String region, String email,
                    String categoryName, double rate, String code,
                    String tin, String taxpayerName, String address,
                    String employerName, String employerTIN, String contact) {
        
        super(id, createdDate, updatedDate, authorityName, region, email,
              categoryName, rate, code, tin, taxpayerName, address);
        
        if (employerTIN == null || !employerTIN.matches("\\d{9}")) {
            throw new IllegalArgumentException("Employer TIN must be a valid 9-digit TIN.");
        }
        
        if (contact == null || !contact.matches("\\d{10}")) {
            throw new IllegalArgumentException("Contact phone must be 10 digits.");
        }
        
        this.employerName = employerName;
        this.employerTIN = employerTIN;
        this.contact = contact;
    }
    
    public String getEmployerName() { return employerName; }
    public String getEmployerTIN() { return employerTIN; }
    public String getContact() { return contact; }
    
}
