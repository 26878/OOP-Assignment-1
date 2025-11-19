package id26878.q1;

public class StockItem extends Product{
    private int quantityAvailable;
    private int reorderLevel;

    public StockItem(int id, String createdDate, String updatedDate, 
                     String warehouseName, String location, String contactNumber,
                     String categoryName, String categoryCode,
                     String supplierName, String supplierEmail, String supplierPhone,
                     String productName, double unitPrice, int stockLimit,
                     int quantityAvailable, int reorderLevel) {
        
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, 
              categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
              productName, unitPrice, stockLimit);
        
        // Validation: quantityAvailable >= 0
        if (quantityAvailable < 0) {
            throw new IllegalArgumentException("Quantity available must be non-negative.");
        }
        
        // Validation: reorderLevel >= 0
        if (reorderLevel < 0) {
            throw new IllegalArgumentException("Reorder level must be non-negative.");
        }
        
        this.quantityAvailable = quantityAvailable;
        this.reorderLevel = reorderLevel;
    }

    public int getQuantityAvailable() { return quantityAvailable; }
    public int getReorderLevel() { return reorderLevel; }
    
}
