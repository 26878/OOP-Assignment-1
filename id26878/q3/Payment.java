package id26878.q3;

public class Payment extends TaxAssessment{
    private String paymentDate;
    private double paymentAmount;

    public Payment(int id, String createdDate, String updatedDate,
                   String authorityName, String region, String email,
                   String categoryName, double rate, String code,
                   String tin, String taxpayerName, String address,
                   String employerName, String employerTIN, String contact,
                   String employeeName, double salary, String employeeTIN,
                   String declarationMonth, double totalIncome,
                   String assessmentDate, double assessedTax,
                   String paymentDate, double paymentAmount) {
        
        super(id, createdDate, updatedDate, authorityName, region, email,
              categoryName, rate, code, tin, taxpayerName, address,
              employerName, employerTIN, contact,
              employeeName, salary, employeeTIN,
              declarationMonth, totalIncome,
              assessmentDate, assessedTax);
        
        if (paymentAmount <= 0) {
            throw new IllegalArgumentException("Payment amount must be greater than 0.");
        }
        
        this.paymentDate = paymentDate;
        this.paymentAmount = paymentAmount;
    }
    
    public String getPaymentDate() { return paymentDate; }
    public double getPaymentAmount() { return paymentAmount; }
    
}
