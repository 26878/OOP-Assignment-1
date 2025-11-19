package id26878.q4;

public class Organization extends Entity{
    private String orgName;
    private String address;
    private String contactEmail;

    public Organization(int id, String createdDate, String updatedDate,
                        String orgName, String address, String contactEmail) {
        
        super(id, createdDate, updatedDate);
        
        if (contactEmail == null || !contactEmail.contains("@")) {
            throw new IllegalArgumentException("Contact email must be a valid format.");
        }
        
        this.orgName = orgName;
        this.address = address;
        this.contactEmail = contactEmail;
    }
    
    public String getOrgName() { return orgName; }
    public String getAddress() { return address; }
    public String getContactEmail() { return contactEmail; }
    
}
