package id26878.q1;

public class Supplier extends Category{
    private String supplierName;
    private String supplierEmail;
    private String supplierPhone;

    public Supplier(int id, String createdDate, String updatedDate, 
                    String warehouseName, String location, String contactNumber,
                    String categoryName, String categoryCode,
                    String supplierName, String supplierEmail, String supplierPhone) {
        
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode);
        
        // Validation: Valid Email (must contain '@')
        if (supplierEmail == null || !supplierEmail.contains("@") || supplierEmail.length() < 5) {
            throw new IllegalArgumentException("Supplier email must be a valid format.");
        }
        
        // Validation: 10-digit phone
        if (supplierPhone == null || !supplierPhone.matches("\\d{10}")) {
            throw new IllegalArgumentException("Supplier phone number must be exactly 10 digits.");
        }
        
        this.supplierName = supplierName;
        this.supplierEmail = supplierEmail;
        this.supplierPhone = supplierPhone;
    }
    
    public String getSupplierName() { return supplierName; }
    public String getSupplierEmail() { return supplierEmail; }
    public String getSupplierPhone() { return supplierPhone; }
}

