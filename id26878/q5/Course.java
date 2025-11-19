package id26878.q5;

public class Course extends Department{
    private String courseName;
    private String courseCode;
    private double credits;

    public Course(int id, String createdDate, String updatedDate,
                  String institutionName, String code, String address,
                  String departmentName, String departmentHead,
                  String courseName, String courseCode, double credits) {
        
        super(id, createdDate, updatedDate, institutionName, code, address,
              departmentName, departmentHead);
        
        if (credits <= 0) {
            throw new IllegalArgumentException("Course credits must be greater than 0.");
        }
        
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.credits = credits;
    }
    
    public String getCourseName() { return courseName; }
    public String getCourseCode() { return courseCode; }
    public double getCredits() { return credits; }
    
}
