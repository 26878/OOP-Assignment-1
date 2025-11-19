package id26878.q5;

public class LeaveRequest extends AttendanceRecord{
    private String requestDate;
    private String reason;
    private boolean approved;
    private double totalAbsent = 0.0;

    public LeaveRequest(int id, String createdDate, String updatedDate,
                        String institutionName, String code, String address,
                        String departmentName, String departmentHead,
                        String courseName, String courseCode, double credits,
                        String instructorName, String email, String phone,
                        String studentName, int studentID, int age,
                        String sessionDate, String topic,
                        int studentId, int sessionId, String status,
                        String requestDate, String reason, boolean approved) {
        
        super(id, createdDate, updatedDate, institutionName, code, address,
              departmentName, departmentHead,
              courseName, courseCode, credits,
              instructorName, email, phone,
              studentName, studentID, age,
              sessionDate, topic,
              studentId, sessionId, status);
        
        if (reason == null || reason.isEmpty()) {
            throw new IllegalArgumentException("Reason for leave cannot be empty.");
        }
        
        this.requestDate = requestDate;
        this.reason = reason;
        this.approved = approved;
        
        if (approved && "ABSENT".equalsIgnoreCase(getStatus())) {
            this.totalAbsent = 1.0; 
        }
    }
    
    public String getRequestDate() { return requestDate; }
    public String getReason() { return reason; }
    public boolean isApproved() { return approved; }
    public double getTotalAbsent() { return totalAbsent; }
    
}
