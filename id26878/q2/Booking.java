package id26878.q2;

public class Booking extends Passenger{
    private String bookingDate;
    private String seatNumber;
    private String travelClass;

    public Booking(int id, String createdDate, String updatedDate,
                   String airportName, String code, String location,
                   String airlineName, String airlineCode, String contactEmail,
                   String flightNumber, String departure, String destination, double baseFare,
                   String pilotName, String licenseNumber, int experienceYears,
                   String crewName, String role, String shift,
                   String passengerName, int age, String gender, String contact,
                   String bookingDate, String seatNumber, String travelClass) {
        
        super(id, createdDate, updatedDate, airportName, code, location,
              airlineName, airlineCode, contactEmail,
              flightNumber, departure, destination, baseFare,
              pilotName, licenseNumber, experienceYears,
              crewName, role, shift,
              passengerName, age, gender, contact);
        
        // Validation: class = "Economy/Business/First" 
        String upperClass = travelClass != null ? travelClass.toUpperCase() : "";
        if (!upperClass.equals("ECONOMY") && !upperClass.equals("BUSINESS") && !upperClass.equals("FIRST")) {
            throw new IllegalArgumentException("Travel class must be 'Economy', 'Business', or 'First'.");
        }
        
        this.bookingDate = bookingDate;
        this.seatNumber = seatNumber;
        this.travelClass = travelClass;
    }
    
    public String getTravelClass() { return travelClass; }
    
}
