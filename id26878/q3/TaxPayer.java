package id26878.q3;

public class TaxPayer extends TaxCategory {
    private String tin;
    private String taxpayerName;
    private String address;

    public TaxPayer(int id, String createdDate, String updatedDate,
                    String authorityName, String region, String email,
                    String categoryName, double rate, String code,
                    String tin, String taxpayerName, String address) {
        
        
        super(id, createdDate, updatedDate, 
              authorityName, region, email,
              categoryName, rate, code);
        
        if (tin == null || !tin.matches("\\d{9}")) {
            throw new IllegalArgumentException("TIN must be exactly 9 digits.");
        }
        
        if (taxpayerName == null || taxpayerName.isEmpty()) {
            throw new IllegalArgumentException("Taxpayer name cannot be empty.");
        }
        
        this.tin = tin;
        this.taxpayerName = taxpayerName;
        this.address = address;
    }
    
    public String getTin() { return tin; }
    public String getTaxpayerName() { return taxpayerName; }
    public String getAddress() { return address; }
}