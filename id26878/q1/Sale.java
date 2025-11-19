package id26878.q1;

public class Sale extends Purchase{
    private String saleDate;
    private int soldQuantity;
    private String customerName;

    public Sale(int id, String createdDate, String updatedDate, 
                String warehouseName, String location, String contactNumber,
                String categoryName, String categoryCode,
                String supplierNameParent, String supplierEmail, String supplierPhone,
                String productName, double unitPrice, int stockLimit,
                int quantityAvailable, int reorderLevel,
                String purchaseDate, int purchasedQuantity, String supplierNamePurchase,
                String saleDate, int soldQuantity, String customerName) {
        
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, 
              categoryName, categoryCode, supplierNameParent, supplierEmail, supplierPhone,
              productName, unitPrice, stockLimit, quantityAvailable, reorderLevel,
              purchaseDate, purchasedQuantity, supplierNamePurchase);
        
        // Validation: soldQuantity > 0
        if (soldQuantity <= 0) {
            throw new IllegalArgumentException("Sold quantity must be greater than 0.");
        }
        
        // Validation: date valid
        if (saleDate == null || saleDate.isEmpty()) {
            throw new IllegalArgumentException("Sale date cannot be null or empty.");
        }
        
        this.saleDate = saleDate;
        this.soldQuantity = soldQuantity;
        this.customerName = customerName;
    }

    public String getSaleDate() { return saleDate; }
    public int getSoldQuantity() { return soldQuantity; }
    public String getCustomerName() { return customerName; }
    
}
