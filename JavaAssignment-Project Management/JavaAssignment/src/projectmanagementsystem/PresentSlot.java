/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projectmanagementsystem;

/**
 *
 * @author Jee
 */
public class PresentSlot {
    private String presentID;
    private String studentID;
    private String supervisorName;
    private String studentName;
    private String date;
    private String time;
    private String assessmentType;

    public PresentSlot(String presentID, String studentID, String supervisorName, String studentName, String date, String time, String assessmentType) {
        this.presentID = presentID;
        this.studentID = studentID;
        this.supervisorName = supervisorName;
        this.studentName = studentName;
        this.date = date;
        this.time = time;
        this.assessmentType = assessmentType;
    }

    public String getStudentID() {
        return studentID;
    }

    public void setStudentID(String studentID) {
        this.studentID = studentID;
    }

    

    public String getPresentID() {
        return presentID;
    }

    public void setPresentID(String presentID) {
        this.presentID = presentID;
    }

    public String getSupervisorName() {
        return supervisorName;
    }

    public void setSupervisorName(String supervisorName) {
        this.supervisorName = supervisorName;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getAssessmentType() {
        return assessmentType;
    }

    public void setAssessmentType(String assessmentType) {
        this.assessmentType = assessmentType;
    }

    
   
    public static int generateNextId() {
        // Find the maximum ID currently in use
        int maxId = 0;
        for (PresentSlot slot : DataIO.presentSlot) {
            int id = Integer.parseInt(slot.getPresentID());
            if (id > maxId) {
                maxId = id;
            }
        }
        // Increment the maximum ID by 1 to generate the next ID
        return maxId + 1;
    }
}


