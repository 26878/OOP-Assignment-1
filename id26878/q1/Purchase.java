package id26878.q1;

public class Purchase extends StockItem{
    private String purchaseDate;
    private int purchasedQuantity;
    private String supplierName;

    public Purchase(int id, String createdDate, String updatedDate, 
                    String warehouseName, String location, String contactNumber,
                    String categoryName, String categoryCode,
                    String supplierNameParent, String supplierEmail, String supplierPhone,
                    String productName, double unitPrice, int stockLimit,
                    int quantityAvailable, int reorderLevel,
                    String purchaseDate, int purchasedQuantity, String supplierName) {
        
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, 
              categoryName, categoryCode, supplierNameParent, supplierEmail, supplierPhone,
              productName, unitPrice, stockLimit, quantityAvailable, reorderLevel);
        
        // Validation: quantity > 0
        if (purchasedQuantity <= 0) {
            throw new IllegalArgumentException("Purchased quantity must be greater than 0.");
        }
        
        // Validation: date not null
        if (purchaseDate == null || purchaseDate.isEmpty()) {
            throw new IllegalArgumentException("Purchase date cannot be null.");
        }
        
        this.purchasedQuantity = purchasedQuantity;
        this.purchaseDate = purchaseDate;
        this.supplierName = supplierName;
    }

    public String getPurchaseDate() { return purchaseDate; }
    public int getPurchasedQuantity() { return purchasedQuantity; }
    public String getSupplierName() { return supplierName; }
    
}
