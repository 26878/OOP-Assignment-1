package id26878.q2;

public class Passenger extends CabinCrew{
    private String passengerName;
    private int age;
    private String gender;
    private String contact;

    public Passenger(int id, String createdDate, String updatedDate,
                     String airportName, String code, String location,
                     String airlineName, String airlineCode, String contactEmail,
                     String flightNumber, String departure, String destination, double baseFare,
                     String pilotName, String licenseNumber, int experienceYears,
                     String crewName, String role, String shift,
                     String passengerName, int age, String gender, String contact) {
        
        super(id, createdDate, updatedDate, airportName, code, location,
              airlineName, airlineCode, contactEmail,
              flightNumber, departure, destination, baseFare,
              pilotName, licenseNumber, experienceYears,
              crewName, role, shift);
        
        // Validation: age > 0 
        if (age <= 0) {
            throw new IllegalArgumentException("Age must be greater than 0.");
        }
        
        // Validation: gender valid (using simple check) 
        String upperGender = gender != null ? gender.toUpperCase() : "";
        if (!upperGender.equals("MALE") && !upperGender.equals("FEMALE") && !upperGender.equals("OTHER")) {
            throw new IllegalArgumentException("Gender must be valid (MALE, FEMALE, or OTHER).");
        }
        
        this.passengerName = passengerName;
        this.age = age;
        this.gender = gender;
        this.contact = contact;
    }
    
    public String getPassengerName() { return passengerName; }
    public int getAge() { return age; }
    public String getContact() { return contact; }
    
}
