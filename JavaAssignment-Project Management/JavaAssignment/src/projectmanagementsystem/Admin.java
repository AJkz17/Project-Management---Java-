package projectmanagementsystem;

public class Admin extends User {
    public Admin(String name, String id, String username, String password, boolean isStaff, String role, String secCode) {
        super(name, id, username, password, true, "Admin", secCode);
    }

   public void registerStudent(Student student) {
        // Method to register a new student in the system
        // Implementation logic here
    }

    public void registerLecturer(Lecturer lecturer) {
        // Method to register a new lecturer in the system
        // Implementation logic here
    }

    public void amendStudentDetails(Student student) {
        // Method to amend student details (edit/delete)
        // Implementation logic here
    }

    public void amendLecturerDetails(Lecturer lecturer) {
        // Method to amend lecturer details (edit/delete)
        // Implementation logic here
    }

    public void allotProjectManagerRole(Lecturer lecturer) {
        // Method to allot the project manager role to a lecturer
        // Implementation logic here
    }

    public void editProjectManagerRole(Lecturer lecturer) {
        // Method to edit/remove the project manager role from a lecturer
        // Implementation logic here
    }
    
    
    public static int generateNextId() {
        // Find the maximum ID currently in use
        int maxId = 0;
        for (Admin admin : DataIO.adminData) {
            int id = Integer.parseInt(admin.getId());
            if (id > maxId) {
                maxId = id;
            }
        }
    // Increment the maximum ID by 1 to generate the next ID
    return maxId + 1;
    }
}
