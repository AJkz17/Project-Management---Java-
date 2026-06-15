package projectmanagementsystem;

/**
 *
 * @author tanyo
 */
public class Lecturer extends User {
    private String schoolOfStud;
    private String secondaryRole;
    
    
    public Lecturer(String name, String id, String username, String password, boolean isStaff, String role, String secCode, String schoolOfStud, String secondaryRole) {
        super(name, id, username, password, true, "Lecturer", secCode);
       
        this.schoolOfStud = schoolOfStud;
        this.secondaryRole = secondaryRole;
    }

    public String getSchoolOfStud() {
        return schoolOfStud;
    }

    public void setSchoolOfStud(String schoolOfStud) {
        this.schoolOfStud = schoolOfStud;
    }

    public String getSecondaryRole() {
        return secondaryRole;
    }

    public void setSecondaryRole(String secondaryRole) {
        this.secondaryRole = secondaryRole;
    }

    public void removePMRole() {
        this.secondaryRole = "None";
    }
    
    
    public static int generateNextId() {    
        // Find the maximum ID currently in use
        int maxId = 0;
        for (Lecturer lecturer : DataIO.lecturerData) {
            int id = Integer.parseInt(lecturer.getId());
            if (id > maxId) {
                maxId = id;
            }
        }
    // Increment the maximum ID by 1 to generate the next ID
    return maxId + 1;
    }
}