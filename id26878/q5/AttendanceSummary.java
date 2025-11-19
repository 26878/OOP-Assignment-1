package id26878.q5;

public final class AttendanceSummary extends LeaveRequest { 
    private String reportDate;
    private double totalPresent; 
    private double totalAbsent; 
    private double attendancePercentage;

    public AttendanceSummary(int id, String createdDate, String updatedDate,
                             String institutionName, String code, String address,
                             String departmentName, String departmentHead,
                             String courseName, String courseCode, double credits,
                             String instructorName, String email, String phone,
                             String studentName, int studentID, int age,
                             String sessionDate, String topic,
                             int studentId, int sessionId, String status,
                             String requestDate, String reason, boolean approved,
                             String reportDate, double totalPresent, double totalAbsent) {
        
        super(id, createdDate, updatedDate, institutionName, code, address,
              departmentName, departmentHead,
              courseName, courseCode, credits,
              instructorName, email, phone,
              studentName, studentID, age,
              sessionDate, topic,
              studentId, sessionId, status,
              requestDate, reason, approved);
        
        this.reportDate = reportDate;
        this.totalPresent = totalPresent;
        this.totalAbsent = totalAbsent;
        this.attendancePercentage = generateSummary();
    }

    public double generateSummary() {
        double sessions = getTotalSessions();
        if (sessions == 0) return 0.0;
        
        return (totalPresent / sessions) * 100.0;
    }
    
    public void printReport() {
        String studentId = "26878";
        
        System.out.println("==============================================");
        System.out.println("  ATTENDANCE SUMMARY (ID: " + studentId + ")");
        System.out.println("  Report Date: " + reportDate);
        System.out.println("==============================================");
        
        System.out.println("--- ACADEMIC DETAILS ---");
    
        System.out.println("  Institution:    " + getInstitutionName() + " (" + getCode() + ")");
        System.out.println("  Department:     " + getDepartmentName() + " (Head: " + getDepartmentHead() + ")");
        System.out.println("  Course:         " + getCourseName() + " (" + getCourseCode() + ")");
        System.out.println("  Instructor:     " + getInstructorName());

        System.out.println("\n--- STUDENT & ATTENDANCE DATA ---");
        System.out.println("  Student Name:   " + getStudentName());
        System.out.println("  Total Sessions: " + String.format("%.0f", getTotalSessions()));
        System.out.println("  Total Present:  " + String.format("%.0f", totalPresent));
        System.out.println("  Total Absent:   " + String.format("%.0f", totalAbsent));
        
        System.out.println("\n--- SUMMARY ---");
        System.out.printf("  Attendance %%:   %.2f%%%n", attendancePercentage);
        System.out.println("  Latest Session: " + getSessionDate() + " (" + getStatus() + ")");
        
        System.out.println("==============================================");
    }
}