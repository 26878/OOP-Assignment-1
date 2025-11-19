package id26878.q2;

public class Airline extends Airport{
    private String airlineName;
    private String airlineCode;
    private String contactEmail;

    public Airline(int id, String createdDate, String updatedDate,
                   String airportName, String code, String location,
                   String airlineName, String airlineCode, String contactEmail) {
        
        super(id, createdDate, updatedDate, airportName, code, location);
        
        // Validation: code 2-4 letters 
        if (airlineCode == null || !airlineCode.matches("[A-Za-z]{2,4}")) {
            throw new IllegalArgumentException("Airline code must be 2 to 4 letters.");
        }
        
        // Validation: valid email 
        if (contactEmail == null || !contactEmail.contains("@")) {
            throw new IllegalArgumentException("Contact email must be a valid email format.");
        }
        
        this.airlineName = airlineName;
        this.airlineCode = airlineCode;
        this.contactEmail = contactEmail;
    }
    
    public String getAirlineName() { return airlineName; }
    public String getAirlineCode() { return airlineCode; }
    public String getContactEmail() { return contactEmail; }
    
}
