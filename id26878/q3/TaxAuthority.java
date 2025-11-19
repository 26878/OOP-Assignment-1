package id26878.q3;

public class TaxAuthority extends Entity{
    private String authorityName;
    private String region;
    private String email;

    public TaxAuthority(int id, String createdDate, String updatedDate,
                        String authorityName, String region, String email) {
        
        super(id, createdDate, updatedDate);
        
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Email must be a valid format.");
        }
        
        this.authorityName = authorityName;
        this.region = region;
        this.email = email;
    }
    
    public String getAuthorityName() { return authorityName; }
    public String getRegion() { return region; }
    public String getEmail() { return email; }
    
}
