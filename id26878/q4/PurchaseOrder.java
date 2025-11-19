package id26878.q4;

public class PurchaseOrder extends Product{
    private String poNumber;
    private String orderDate;
    private double totalAmount;

    public PurchaseOrder(int id, String createdDate, String updatedDate,
                         String orgName, String address, String contactEmail,
                         String deptName, String deptCode,
                         String supplierName, String supplierTIN, String contact,
                         String productName, double unitPrice, int quantity,
                         String poNumber, String orderDate, double totalAmount) {
        
        super(id, createdDate, updatedDate, orgName, address, contactEmail,
              deptName, deptCode, supplierName, supplierTIN, contact,
              productName, unitPrice, quantity);
        
        if (totalAmount <= 0) {
            throw new IllegalArgumentException("Total amount must be greater than 0.");
        }
        
        this.poNumber = poNumber;
        this.orderDate = orderDate;
        
        // The totalAmount should ideally be calculated as unitPrice * quantity, but
        // for assignment purposes, we validate the input parameter 'totalAmount'.
        this.totalAmount = totalAmount; 
    }
    
    public String getPoNumber() { return poNumber; }
    public String getOrderDate() { return orderDate; }
    public double getTotalAmount() { return totalAmount; }
    
}
