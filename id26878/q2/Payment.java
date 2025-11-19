package id26878.q2;

public class Payment extends Booking {
    private String paymentDate;
    private String paymentMethod;
    private double amountPaid;
    private double taxRate = 0.18; 
    private double discountRate = 0.05;

    public Payment(int id, String createdDate, String updatedDate,
                   String airportName, String code, String location,
                   String airlineName, String airlineCode, String contactEmail,
                   String flightNumber, String departure, String destination, double baseFare,
                   String pilotName, String licenseNumber, int experienceYears,
                   String crewName, String role, String shift,
                   String passengerName, int age, String gender, String contact,
                   String bookingDate, String seatNumber, String travelClass,
                   String paymentDate, String paymentMethod, double amountPaid) {
        
        // Calling the parent constructor with all required parameters.
        super(id, createdDate, updatedDate,
              airportName, code, location,
              airlineName, airlineCode, contactEmail,
              flightNumber, departure, destination, baseFare,
              pilotName, licenseNumber, experienceYears,
              crewName, role, shift,
              passengerName, age, gender, contact,
              bookingDate, seatNumber, travelClass);
        
        if (amountPaid <= 0) {
            throw new IllegalArgumentException("Amount paid must be greater than 0.");
        }
        
        if (paymentMethod == null || paymentMethod.isEmpty()) {
            throw new IllegalArgumentException("Payment method cannot be empty.");
        }
        
        this.paymentDate = paymentDate;
        this.paymentMethod = paymentMethod;
        this.amountPaid = amountPaid;
    }
    
    // Getters for tax/discount are required by the final class Ticket's calculateFare() method.
    public double getTaxRate() { return taxRate; }
    public double getDiscountRate() { return discountRate; }
    
    // Getters for local fields (required for full encapsulation)
    public String getPaymentDate() { return paymentDate; }
    public String getPaymentMethod() { return paymentMethod; }
    public double getAmountPaid() { return amountPaid; }
}