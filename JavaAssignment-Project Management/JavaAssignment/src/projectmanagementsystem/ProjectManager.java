package projectmanagementsystem;

/**
 *
 * @author tanyo
 */
public interface ProjectManager {
    void displayProjectDetails();
    
    void deleteProject(String projectID);
    
    boolean validateInput(String intakeId, String studentName, String supervisorName, String assessmentType, 
        String firstMarkerName, String secondMarkerName);
    
    void modifyProjectDetails(String projectId, String intakeId, String studentName, String supervisorName, 
            String assessmentType, String firstMarkerName, String secondMarkerName);
}