package id26878.q5;

public class ClassSession extends Student{
    private String sessionDate;
    private String topic;
    private double totalSessions = 10.0; 

    public ClassSession(int id, String createdDate, String updatedDate,
                        String institutionName, String code, String address,
                        String departmentName, String departmentHead,
                        String courseName, String courseCode, double credits,
                        String instructorName, String email, String phone,
                        String studentName, int studentID, int age,
                        String sessionDate, String topic) {
        
        super(id, createdDate, updatedDate, institutionName, code, address,
              departmentName, departmentHead,
              courseName, courseCode, credits,
              instructorName, email, phone,
              studentName, studentID, age);
        
        if (sessionDate == null || sessionDate.isEmpty()) {
            throw new IllegalArgumentException("Session date cannot be null or empty.");
        }
        if (topic == null || topic.isEmpty()) {
            throw new IllegalArgumentException("Topic cannot be null or empty.");
        }
        
        this.sessionDate = sessionDate;
        this.topic = topic;
    }
    
    public String getSessionDate() { return sessionDate; }
    public String getTopic() { return topic; }
    public double getTotalSessions() { return totalSessions; }
    
}
