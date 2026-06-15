package projectmanagementsystem;

/**
 *
 * @author tanyo
 */
public class Student extends User {
    
    private String intake_ID;
    
    
    public Student(String name, String id, String username, String password, boolean isStaff, String role, String secCode, String intake_ID) {
        super(name, id, username, password, false, "Student", secCode);
        this.intake_ID = intake_ID;
    }

    public String getIntake_ID() {
        return intake_ID;
    }

    public void setIntake_ID(String intake_ID) {
        this.intake_ID = intake_ID;
    }
    
    public static int generateNextId() {
        // Find the maximum ID currently in use
        int maxId = 0;
        for (Student student : DataIO.studentData) {
            int id = Integer.parseInt(student.getId());
            if (id > maxId) {
                maxId = id;
            }
        }
    // Increment the maximum ID by 1 to generate the next ID
    return maxId + 1;
    }
    
    
}
