package projectmanagementsystem;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


public class Project {

    private String projectID;
    private String intakeID;
    private String studentID;
    private String supervisorID;
    private String assessmentType;
    private String firstMarkerID;
    private String secondMarkerID;
    private String filePath;
    private String dateOfCreation;
    private String submissionStatus;
    private String firstMarkerGrade;
    private String secondMarkerGrade;
    private String finalGrade;
    private String feedback;
    private String submissDate;
    private String dateOfDeadline;

    public Project(String projectID, String intakeID, String studentID, String supervisorID, String assessmentType, String firstMarkerID, String secondMarkerID, String filePath, String dateOfCreation,
                   String submissionStatus, String firstMarkerGrade, String secondMarkerGrade, String finalGrade, String feedback, String submissDate, String dateOfDeadline) {
        this.projectID = projectID;
        this.intakeID = intakeID;
        this.studentID = studentID;
        this.supervisorID = supervisorID;
        this.assessmentType = assessmentType;
        this.firstMarkerID = firstMarkerID;
        this.secondMarkerID = secondMarkerID;
        this.filePath = filePath;
        this.dateOfCreation = dateOfCreation;
        this.submissionStatus = submissionStatus;
        this.firstMarkerGrade = firstMarkerGrade;
        this.secondMarkerGrade = secondMarkerGrade;
        this.finalGrade = finalGrade;
        this.feedback = feedback;
        this.submissDate = submissDate;
        this.dateOfDeadline = dateOfDeadline;
    }

    public String getProjectId() {
        return projectID;
    }

    public void setProjectId(String projectId) {
        this.projectID = projectId;
    }

    public String getIntakeId() {
        return intakeID;
    }

    public void setIntakeId(String intakeId) {
        this.intakeID = intakeId;
    }

    public String getStudentId() {
        return studentID;
    }

    public void setStudentId(String studentId) {
        this.studentID = studentId;
    }

    public String getSupervisorId() {
        return supervisorID;
    }

    public String getFilePath() {
        return filePath;
    }
    public void setSupervisorId(String supervisorId) {
        this.supervisorID = supervisorId;
    }

    public String getFirstMarkerId() {
        return firstMarkerID;
    }

    public void setFirstMarkerId(String firstMarkerId) {
        this.firstMarkerID = firstMarkerId;
    }

    public String getSecondMarkerId() {
        return secondMarkerID;
    }

    public void setSecondMarkerId(String secondMarkerId) {
        this.secondMarkerID = secondMarkerId;
    }
    
    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public String getAssessmentType() {
        return assessmentType;
    }

    public void setAssessmentType(String assessmentType) {
        this.assessmentType = assessmentType;
    }

    public String getSubmissionStatus() {
        return submissionStatus;
    }

    public void setSubmissionStatus(String submissionStatus) {
        this.submissionStatus = submissionStatus;
    }

    public String getFirstMarkerGrade() {
        return firstMarkerGrade;
    }

    public void setFirstMarkerGrade(String firstMarkerGrade) {
        this.firstMarkerGrade = firstMarkerGrade;
    }

    public String getSecondMarkerGrade() {
        return secondMarkerGrade;
    }

    public void setSecondMarkerGrade(String secondMarkerGrade) {
        this.secondMarkerGrade = secondMarkerGrade;
    }

    public String getFinalGrade() {
        return finalGrade;
    }

    public void setFinalGrade(String finalGrade) {
        this.finalGrade = finalGrade;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public String getDateOfCreation() {
        return dateOfCreation;
    }

    public void setDateOfCreation(String dateOfCreation) {
        this.dateOfCreation = dateOfCreation;
    }

    public String getSubmissDate() {
        return submissDate;
    }

    public void setSubmissDate(String submissDate) {
        this.submissDate = submissDate;
    }

    public String getDateOfDeadline() {
        return dateOfDeadline;
    }

    public void setDateOfDeadline(String dateOfDeadline) {
        this.dateOfDeadline = dateOfDeadline;
    }
    
    public boolean isOverdue() {
    LocalDate currentDate = LocalDate.now();
    LocalDate deadlineDate = LocalDate.parse(dateOfDeadline, DateTimeFormatter.ofPattern("yyyy/MM/dd"));
    return currentDate.isAfter(deadlineDate);
    }

    public double calculateOverallGrade() {
    double firstMarkerGradeValue = Double.parseDouble(firstMarkerGrade);
    double secondMarkerGradeValue = Double.parseDouble(secondMarkerGrade);
    return (firstMarkerGradeValue + secondMarkerGradeValue) / 2.0;
    }
     
    public static int generateNextId() {
        // Find the maximum ID currently in use
        int maxId = 0;
        for (Project project : DataIO.projectData) {
            int id = Integer.parseInt(project.getProjectId());
            if (id > maxId) {
                maxId = id;
            }
        }
        // Increment the maximum ID by 1 to generate the next ID
        return maxId + 1;
    }
}
