package id26878.q4;

public class ProcurementReport extends Invoice{
    private String reportDate;
    private String summary;

    public ProcurementReport(int id, String createdDate, String updatedDate,
                             String orgName, String address, String contactEmail,
                             String deptName, String deptCode,
                             String supplierName, String supplierTIN, String contact,
                             String productName, double unitPrice, int quantity,
                             String poNumber, String orderDate, double totalAmount,
                             String deliveryDate, String deliveredBy,
                             String inspectorName, String status, String remarks,
                             String invoiceNo, double invoiceAmount,
                             String reportDate, String summary) {
        
        super(id, createdDate, updatedDate, orgName, address, contactEmail,
              deptName, deptCode, supplierName, supplierTIN, contact,
              productName, unitPrice, quantity,
              poNumber, orderDate, totalAmount,
              deliveryDate, deliveredBy,
              inspectorName, status, remarks,
              invoiceNo, invoiceAmount);
        
        this.reportDate = reportDate;
        this.summary = summary;
    }

    public double calculateTotal() {
        // Method: calculateTotal() = sum of all invoice amounts
        // Since we only have one Invoice in the chain, we return its amount.
        return getInvoiceAmount();
    }
    
    public void generateReport() {
        String studentId = "26878";
        double totalCost = calculateTotal();
        
        System.out.println("==============================================");
        System.out.println("  PROCUREMENT REPORT (Ola Isaro " + studentId + ")");
        System.out.println("  Report Date: " + reportDate);
        System.out.println("==============================================");
        
        System.out.println("--- TRANSACTION DETAILS ---");
        System.out.println("  Supplier:       " + getSupplierName() + " (TIN: " + getSupplierTIN() + ")");
        System.out.println("  PO Number:      " + getPoNumber() + " on " + getOrderDate());
        System.out.println("  Invoice No:     " + getInvoiceNo());
        System.out.printf("  Invoice Amount: Rwf %,.2f%n", getInvoiceAmount());

        System.out.println("\n--- ITEM & DELIVERY STATUS ---");
        System.out.println("  Product:        " + getProductName() + " (Qty: " + getQuantity() + ")");
        System.out.println("  Delivery Date:  " + getDeliveryDate());
        System.out.println("  Inspection Status: " + getStatus());
        System.out.println("  Inspector:      " + getInspectorName());
        
        System.out.println("\n--- FINANCIAL SUMMARY ---");
        System.out.printf("  **TOTAL COST:** Rwf %,.2f%n", totalCost);
        System.out.println("\n  Summary: " + summary);
        System.out.println("==============================================");
    }
    
}
