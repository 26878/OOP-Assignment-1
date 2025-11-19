package id26878.q5;

public class Student extends Instructor{
    private String studentName;
    private int studentID;
    private int age;

    public Student(int id, String createdDate, String updatedDate,
                   String institutionName, String code, String address,
                   String departmentName, String departmentHead,
                   String courseName, String courseCode, double credits,
                   String instructorName, String email, String phone,
                   String studentName, int studentID, int age) {
        
        super(id, createdDate, updatedDate, institutionName, code, address,
              departmentName, departmentHead,
              courseName, courseCode, credits,
              instructorName, email, phone);
        
        if (age <= 0) {
            throw new IllegalArgumentException("Student age must be greater than 0.");
        }
        
        this.studentName = studentName;
        this.studentID = studentID;
        this.age = age;
    }
    
    public String getStudentName() { return studentName; }
    public int getStudentID() { return studentID; }
    public int getAge() { return age; }
    
}
