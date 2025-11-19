package id26878.q5;

public class AttendanceRecord extends ClassSession{
    private int studentId; 
    private int sessionId;
    private String status;
    private double totalPresent = 0.0; 

    public AttendanceRecord(int id, String createdDate, String updatedDate,
                            String institutionName, String code, String address,
                            String departmentName, String departmentHead,
                            String courseName, String courseCode, double credits,
                            String instructorName, String email, String phone,
                            String studentName, int studentID, int age,
                            String sessionDate, String topic,
                            int studentId, int sessionId, String status) {
        
        super(id, createdDate, updatedDate, institutionName, code, address,
              departmentName, departmentHead,
              courseName, courseCode, credits,
              instructorName, email, phone,
              studentName, studentID, age,
              sessionDate, topic);
        
        String upperStatus = status != null ? status.toUpperCase() : "";
        if (!"PRESENT".equals(upperStatus) && !("ABSENT".equals(upperStatus))) {
            throw new IllegalArgumentException("Status must be 'Present' or 'Absent'.");
        }
        
        this.studentId = studentId;
        this.sessionId = sessionId;
        this.status = status;
        
        if ("PRESENT".equals(upperStatus)) {
            this.totalPresent = 1.0; 
        }
    }
    
    public int getStudentId() { return studentId; }
    public int getSessionId() { return sessionId; }
    public String getStatus() { return status; }
    public double getTotalPresent() { return totalPresent; }
    
}
