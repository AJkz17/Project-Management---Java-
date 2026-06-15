package projectmanagementsystem;

import javax.swing.JOptionPane;

public class User {
    private String name;
    private String id;
    private String username;
    private String password;
    private boolean isStaff; // Indicates whether the user is a staff member
    private String role; // Role of the user (Admin, Project Manager, Lecturer, etc.)
    private String secCode; // Security code for password reset

    public User(String name, String id, String username, String password, boolean isStaff, String role, String secCode) {
        this.name = name;
        this.id = id;
        this.username = username;
        this.password = password;
        this.isStaff = isStaff;
        this.role = role;
        this.secCode = secCode;
    }

    // Getters and setters for name, id, username, password, isStaff, role, and secCode

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean getIsStaff() {
        return isStaff;
    }

    public void setIsStaff(boolean isStaff) {
        this.isStaff = isStaff;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getSecCode() {
        return secCode;
    }

    public void setSecCode(String secCode) {
        this.secCode = secCode;
    }

    // Other common methods can be added here

    public boolean authenticate(String enteredUsername, String enteredPassword) {
        return this.username.equals(enteredUsername) && this.password.equals(enteredPassword);
    }
    
    public void changePassword(String x){
        try{
            password = x;
        } catch(Exception e){
            JOptionPane.showMessageDialog(null, "Sorry an error occured, please contact Admin."); // null will show at center
        }
    }
    
}
