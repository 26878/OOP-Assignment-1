package id26878.q2;

public class Flight extends Airline{
    private String flightNumber;
    private String departure;
    private String destination;
    private double baseFare;

    public Flight(int id, String createdDate, String updatedDate,
                  String airportName, String code, String location,
                  String airlineName, String airlineCode, String contactEmail,
                  String flightNumber, String departure, String destination, double baseFare) {
        
        super(id, createdDate, updatedDate, airportName, code, location,
              airlineName, airlineCode, contactEmail);
        
        // Validation: fare > 0 
        if (baseFare <= 0) {
            throw new IllegalArgumentException("Base fare must be greater than 0.");
        }
        
        // Validation: fields not empty 
        if (flightNumber == null || departure == null || destination == null ||
            flightNumber.isEmpty() || departure.isEmpty() || destination.isEmpty()) {
            throw new IllegalArgumentException("Flight fields cannot be empty.");
        }
        
        this.flightNumber = flightNumber;
        this.departure = departure;
        this.destination = destination;
        this.baseFare = baseFare;
    }
    
    public double getBaseFare() { return baseFare; }
    public String getFlightNumber() { return flightNumber; }
    public String getDeparture() { return departure; }
    public String getDestination() { return destination; }
    
}
