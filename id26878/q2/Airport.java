package id26878.q2;

public class Airport extends Entity{
    private String airportName;
    private String code;
    private String location;

    public Airport(int id, String createdDate, String updatedDate,
                   String airportName, String code, String location) {
        
        super(id, createdDate, updatedDate);
        
        // Validation: code = 3 uppercase letters 
        if (code == null || !code.matches("[A-Z]{3}")) {
            throw new IllegalArgumentException("Airport code must be exactly 3 uppercase letters (e.g., KGL).");
        }
        
        this.airportName = airportName;
        this.code = code;
        this.location = location;
    }
    
    public String getAirportName() { return airportName; }
    public String getCode() { return code; }
    public String getLocation() { return location; }
    
}
