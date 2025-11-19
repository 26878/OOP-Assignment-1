package id26878.q1;

public class StockReport extends Inventory{
    private String reportDate;
    private String remarks;

    public StockReport(int id, String createdDate, String updatedDate, 
                       String warehouseName, String location, String contactNumber,
                       String categoryName, String categoryCode,
                       String supplierNameParent, String supplierEmail, String supplierPhone,
                       String productName, double unitPrice, int stockLimit,
                       int quantityAvailable, int reorderLevel,
                       String purchaseDate, int purchasedQuantity, String supplierNamePurchase,
                       String saleDate, int soldQuantity, String customerName,
                       String reportDate, String remarks) {
        
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, 
              categoryName, categoryCode, supplierNameParent, supplierEmail, supplierPhone,
              productName, unitPrice, stockLimit, quantityAvailable, reorderLevel,
              purchaseDate, purchasedQuantity, supplierNamePurchase,
              saleDate, soldQuantity, customerName);
        
        this.reportDate = reportDate;
        this.remarks = remarks;
    }

    public void generateReport() {
        String studentId = "26878";
        
        System.out.println("==============================================");
        System.out.println("  STOCK MANAGEMENT REPORT (Ola Isaro " + studentId + ")"); // Output Rule
        System.out.println("  Report Date: " + reportDate);
        System.out.println("==============================================");
        
        System.out.println("--- PRODUCT DETAILS ---");
        System.out.println("  Warehouse:    " + getWarehouseName());
        System.out.println("  Product:      " + getProductName());
        System.out.println("  Unit Price:   Rwf " + String.format("%.2f", getUnitPrice()));

        System.out.println("\n--- INVENTORY SUMMARY (" + studentId + ") ---"); // Output Rule
        System.out.println("  Available Stock: " + getTotalItems() + " units");
        System.out.println("  Stock Value:     Rwf " + String.format("%.2f", getStockValue()));
        System.out.println("  Reorder Level:   " + getReorderLevel());
        
        System.out.println("\n--- TRANSACTION SUMMARY ---");
        System.out.println("  Last Purchased Qty: " + getPurchasedQuantity() + " on " + getPurchaseDate());
        System.out.println("  Last Sold Qty:      " + getSoldQuantity() + " on " + getSaleDate());
        
        System.out.println("\n--- REMARKS ---");
        System.out.println("  " + remarks);
        System.out.println("==============================================");
    }
    
}
