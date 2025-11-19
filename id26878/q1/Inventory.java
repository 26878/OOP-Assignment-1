package id26878.q1;

public class Inventory extends Sale{
    private int totalItems;
    private double stockValue;

    public Inventory(int id, String createdDate, String updatedDate, 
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
              purchaseDate, purchasedQuantity, supplierNamePurchase,
              saleDate, soldQuantity, customerName);
        
        // Calculation: totalItems is the current quantity available (inherited from StockItem)
        this.totalItems = getQuantityAvailable(); 
        
        // Calculation: stockValue = totalItems * unitPrice 
        this.stockValue = (double)this.totalItems * getUnitPrice();
        
        // Validation: totals >= 0
        if (totalItems < 0 || stockValue < 0) {
            throw new IllegalArgumentException("Inventory totals must be non-negative.");
        }
    }

    public int getTotalItems() { return totalItems; }
    public double getStockValue() { return stockValue; }
    
}
