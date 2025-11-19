package id26878.q5;

public class Instructor extends Course{
    private String instructorName;
    private String email;
    private String phone;

    public Instructor(int id, String createdDate, String updatedDate,
                      String institutionName, String code, String address,
                      String departmentName, String departmentHead,
                      String courseName, String courseCode, double credits,
                      String instructorName, String email, String phone) {
        
        super(id, createdDate, updatedDate, institutionName, code, address,
              departmentName, departmentHead,
              courseName, courseCode, credits);
        
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Instructor email must be a valid format.");
        }
        
        if (phone == null || !phone.matches("\\d{10}")) {
            throw new IllegalArgumentException("Instructor phone number must be 10 digits.");
        }
        
        this.instructorName = instructorName;
        this.email = email;
        this.phone = phone;
    }
    
    public String getInstructorName() { return instructorName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    
}
