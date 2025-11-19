package id26878.q1;

public class Warehouse extends Entity{
    private String warehouseName;
    private String location;
    private String contactNumber;

    public Warehouse(int id, String createdDate, String updatedDate,
                     String warehouseName, String location, String contactNumber) {

        super(id, createdDate, updatedDate);

        if (warehouseName == null || warehouseName.isEmpty()) {
            throw new IllegalArgumentException("Warehouse name cannot be empty");
        }
        if (location == null || location.isEmpty()) {
            throw new IllegalArgumentException("Location cannot be empty");
        }
        if (contactNumber == null || contactNumber.length() != 10) {
            throw new IllegalArgumentException("Phone number must be 10 digits");
        }

        this.warehouseName = warehouseName;
        this.location = location;
        this.contactNumber = contactNumber;
    }

    public String getWarehouseName() { return warehouseName; }
    public String getLocation() { return location; }
    public String getContactNumber() { return contactNumber; }
    
}
