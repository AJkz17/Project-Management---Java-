package projectmanagementsystem;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;
import javax.swing.JOptionPane;
import java.util.logging.Logger;
import java.util.logging.Level;

/**
 *
 * @author tanyo
 */
public class DataIO {
    static ArrayList<Admin> adminData = new ArrayList<Admin>();
    static ArrayList<Student> studentData = new ArrayList<Student>();
    static ArrayList<Intake> intakeData = new ArrayList<Intake>();
    static ArrayList<Lecturer> lecturerData = new ArrayList<Lecturer>();
    static ArrayList<Project> projectData = new ArrayList<Project>();
    static ArrayList<PresentSlot> presentSlot = new ArrayList<PresentSlot>();
    
    
    // Common method to read user data from a file
    private static void readAdminData(String filename, ArrayList<Admin> userData) {
        try {
            File userFile = new File(filename);
            Scanner sc = new Scanner(userFile);

            while (sc.hasNextLine()) {
                String name = sc.nextLine();
                String id = sc.nextLine();
                String username = sc.nextLine();
                String password = sc.nextLine();
                boolean isStaff = Boolean.parseBoolean(sc.nextLine());
                String role = sc.nextLine();
                String secCode = sc.nextLine();

                sc.nextLine(); // Skip the empty line

                Admin user = new Admin(name, id, username, password, isStaff, role, secCode);
                userData.add(user);
            }
            sc.close();
        } catch (FileNotFoundException ex) {
            Logger.getLogger(DataIO.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, ex + "\n\nPlease contact Admin ...");
        }
    }

    // Read staff data from file
    public static void readAdmin() {
        readAdminData("src/projectmanagementsystem/Admin.txt", adminData);
    }

    // Read student data from file
    public static void readStudent() {
        try {
            File studFile = new File("src/projectmanagementsystem/Student.txt");
            Scanner sc = new Scanner(studFile);
            
            while(sc.hasNextLine()){
                String name = sc.nextLine();
                String id = sc.nextLine();
                String username = sc.nextLine();               
                String password = sc.nextLine();
                boolean isStaff = Boolean.parseBoolean(sc.nextLine());
                String role = sc.nextLine();
                String secCode = sc.nextLine(); 
                String intake_ID = sc.nextLine();
                sc.nextLine();
                
                studentData.add(new Student(name, id, username, password, isStaff, role, secCode, intake_ID));
                
            }
            sc.close();
            
            
        } catch (FileNotFoundException ex) {
            Logger.getLogger(DataIO.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, ex + "\n\nPlease contact Admin ...");
        }        
    }
    
    public static void readPresentSlot(){
       try {
            File PresentSlotFile = new File("src/projectmanagementsystem/Presentation.txt");
            Scanner sc = new Scanner(PresentSlotFile);
            
            while(sc.hasNextLine()){
                String presentID = sc.nextLine();
                String studentID = sc.nextLine();
                String supervisorName = sc.nextLine();
                String studentName =  sc.nextLine();
                String date = sc.nextLine();
                String time = sc.nextLine();
                String assessmentType = sc.nextLine();
                String status = sc.nextLine();
                
                sc.nextLine();
                
                presentSlot.add(new PresentSlot( presentID,studentID,supervisorName, studentName, date, time,assessmentType,status));
                
            }
            sc.close();
            
        } catch (FileNotFoundException ex) {
            Logger.getLogger(DataIO.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, ex + "\n\nPlease contact Admin ...");
        }
    }
    
    public static void readIntake(){
        try {
            File intakeFile = new File("src/projectmanagementsystem/Intake.txt");
            Scanner sc = new Scanner(intakeFile);
            
            while(sc.hasNextLine()){
                String intakeID = sc.nextLine();
                String intake_name = sc.nextLine();
                String startDate = sc.nextLine();
                String endDate = sc.nextLine();
                
                sc.nextLine();
                
                intakeData.add(new Intake(intakeID, intake_name, startDate, endDate));
                
            }
            sc.close();
            
            
        } catch (FileNotFoundException ex) {
            Logger.getLogger(DataIO.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, ex + "\n\nPlease contact Admin ...");
        }
        
    }
    
    public static void readLecturer(){
        try {
            File lecturerFile = new File("src/projectmanagementsystem/Lecturer.txt");
            Scanner sc = new Scanner(lecturerFile);
            
            while(sc.hasNextLine()){
                String name = sc.nextLine();
                String id = sc.nextLine();
                String username = sc.nextLine();               
                String password = sc.nextLine();
                boolean isStaff = Boolean.parseBoolean(sc.nextLine());
                String role = sc.nextLine();
                String secCode = sc.nextLine(); 
                String schoolOfStud = sc.nextLine();
                String secondaryRole = sc.nextLine();
                
                sc.nextLine();
                
                lecturerData.add(new Lecturer(name, id, username, password, isStaff, role, secCode, schoolOfStud, secondaryRole));
                
            }
            sc.close();
            
        } catch (FileNotFoundException ex) {
            Logger.getLogger(DataIO.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, ex + "\n\nPlease contact Admin ...");
        }
        
    }

    public static void readProject() {
        try {
            File projectFile = new File("src/projectmanagementsystem/Project.txt");
            Scanner sc = new Scanner(projectFile);

            while (sc.hasNextLine()) {
                String projectId = safeNextLine(sc);
                String intakeId = safeNextLine(sc);
                String studentId = safeNextLine(sc);
                String supervisorId = safeNextLine(sc);
                String assessmentType = safeNextLine(sc);
                String firstMarkerId = safeNextLine(sc);
                String secondMarkerId = safeNextLine(sc);
                String filePath = safeNextLine(sc);
                String dateOfCreation = safeNextLine(sc);
                String submissionStatus = safeNextLine(sc);
                String firstMarkerGrade = safeNextLine(sc);
                String secondMarkerGrade = safeNextLine(sc);
                String finalGrade = safeNextLine(sc);
                String feedback = safeNextLine(sc);
                String submissDate = safeNextLine(sc);
                String dateOfDeadline = safeNextLine(sc);

                // Check if there's an empty line before reading the next project
                if (sc.hasNextLine()) {
                    sc.nextLine(); // Skip the empty line
                }

                projectData.add(new Project(projectId, intakeId, studentId, supervisorId, assessmentType, firstMarkerId, secondMarkerId, filePath, dateOfCreation,
                        submissionStatus, firstMarkerGrade, secondMarkerGrade, finalGrade, feedback, submissDate, dateOfDeadline));
            }
            sc.close();
        } catch (FileNotFoundException ex) {
            Logger.getLogger(DataIO.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, ex + "\n\nPlease contact Admin ...");
        }
    }

    private static String safeNextLine(Scanner sc) {
        return sc.hasNextLine() ? sc.nextLine() : "";
    }
    
    // Common method to write user data to a file
    private static void writeAdminData(String filename, ArrayList<Admin> userData) {
        try {
            PrintWriter pw = new PrintWriter(filename);
            for (User user : userData) {
                pw.println(user.getName());
                pw.println(user.getId());
                pw.println(user.getUsername());
                pw.println(user.getPassword());
                pw.println(user.getIsStaff());
                pw.println(user.getRole());
                pw.println(user.getSecCode());
                pw.println();
            }
            pw.close(); // close writer
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null, e + "\n\nPlease contact Admin ...");
        }
    }

    // Write staff data to file
    public static void writeAdmin() {
        writeAdminData("src/projectmanagementsystem/Admin.txt", adminData);
    }
 
    public static void writeStudent(){
        try {
            PrintWriter pw = new PrintWriter("src/projectmanagementsystem/Student.txt");
            for (int i=0; i<studentData.size(); i++){            
                pw.println(studentData.get(i).getName());
                pw.println(studentData.get(i).getId());
                pw.println(studentData.get(i).getUsername());
                pw.println(studentData.get(i).getPassword());
                pw.println(studentData.get(i).getIsStaff());
                pw.println(studentData.get(i).getRole());
                pw.println(studentData.get(i).getSecCode());
                pw.println(studentData.get(i).getIntake_ID());
              
                pw.println();
            }
            pw.close(); // close writer
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null, e + "\n\nPlease contact Admin ...");
        }
    }
    
    public static void writePresent() {
        try {
            PrintWriter pw = new PrintWriter("src/projectmanagementsystem/Presentation.txt");
            for (int i=0; i<presentSlot.size() ; i++) {
                pw.println(presentSlot.get(i).getPresentID());
                pw.println(presentSlot.get(i).getStudentID());
                pw.println(presentSlot.get(i).getSupervisorName());
                pw.println(presentSlot.get(i).getStudentName());
                pw.println(presentSlot.get(i).getDate());
                pw.println(presentSlot.get(i).getTime());
                pw.println(presentSlot.get(i).getAssessmentType());
                pw.println(presentSlot.get(i).getStatus());
                pw.println();
            }
            pw.close(); // close writer
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null, e + "\n\nPlease contact Admin ...");
        }
    }
    
    
    public static void writeIntake(){
        try {
            PrintWriter pw = new PrintWriter("src/projectmanagementsystem/Intake.txt");
            for (int i=0; i<intakeData.size(); i++){
                pw.println(intakeData.get(i).getIntake_ID());
                pw.println(intakeData.get(i).getIntake_name());
                pw.println(intakeData.get(i).getStart_date());
                pw.println(intakeData.get(i).getEnd_date());
                pw.println();
            }
            pw.close(); // close writer
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null, e + "\n\nPlease contact Admin ...");
        }
    }
    
    public static void writeLecturer(){
        try {
            PrintWriter pw = new PrintWriter("src/projectmanagementsystem/Lecturer.txt");
            for (int i=0; i<lecturerData.size(); i++){            
                pw.println(lecturerData.get(i).getName());
                pw.println(lecturerData.get(i).getId());
                pw.println(lecturerData.get(i).getUsername());
                pw.println(lecturerData.get(i).getPassword());
                pw.println(lecturerData.get(i).getIsStaff());
                pw.println(lecturerData.get(i).getRole());
                pw.println(lecturerData.get(i).getSecCode());
                pw.println(lecturerData.get(i).getSchoolOfStud());
                pw.println(lecturerData.get(i).getSecondaryRole());
              
                pw.println();
            }
            
            pw.close(); // close writer
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null, e + "\n\nPlease contact Admin ...");
        }
    }
            
    public static void writeProject(){
        try {
            PrintWriter pw = new PrintWriter("src/projectmanagementsystem/Project.txt");
            for (int i=0; i<projectData.size(); i++){
                pw.println(projectData.get(i).getProjectId());
                pw.println(projectData.get(i).getIntakeId());
                pw.println(projectData.get(i).getStudentId());
                pw.println(projectData.get(i).getSupervisorId());
                pw.println(projectData.get(i).getAssessmentType());
                pw.println(projectData.get(i).getFirstMarkerId());
                pw.println(projectData.get(i).getSecondMarkerId());
                pw.println(projectData.get(i).getFilePath());
                pw.println(projectData.get(i).getDateOfCreation());
                pw.println(projectData.get(i).getSubmissionStatus());
                pw.println(projectData.get(i).getFirstMarkerGrade());
                pw.println(projectData.get(i).getSecondMarkerGrade());
                pw.println(projectData.get(i).getFinalGrade());   
                pw.println(projectData.get(i).getFeedback()); 
                pw.println(projectData.get(i).getSubmissDate()); 
                pw.println(projectData.get(i).getDateOfDeadline()); 
                
                pw.println();
            }
            
            pw.close();
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null, e + "\n\nPlease contact Admin ...");
        }
    }
    
    
        
    public static Admin checkAdminUsername(String x) {
        for (int i = 0; i < adminData.size(); i++) {
            if (x.equals(adminData.get(i).getUsername())) {
                return adminData.get(i); // If a 'Admin' with the given username is found in list, returns 'Admin' object      
            }   
        }
        return null; 
    }
    
    public static Student checkStudentUsername(String x) {
        for (int i = 0; i < studentData.size(); i++) {
            if (x.equals(studentData.get(i).getUsername())) {
                return studentData.get(i); // If a 'Student' with the given username is found in list, returns 'Student' object      
            }   
        }
        return null; 
    }
    
    public static Student checkStudentName(String x) {
        for (int i = 0; i < studentData.size(); i++) {
            if (x.equals(studentData.get(i).getName())) {
                return studentData.get(i); // If a 'Student' with the given username is found in list, returns 'Student' object      
            }   
        }
        return null; 
    }
    
    
    
    
    public static Intake checkIntakeID(String x) {
        for (int i = 0; i < intakeData.size(); i++) {
            if (x.equals(intakeData.get(i).getIntake_ID())) {
                return intakeData.get(i); // If a 'IntakeData' with the given id is found in list, returns 'Intake' object      
            }   
        }
        return null; 
    }
    public static Lecturer checkLecturerUsername(String x) {
        for (int i = 0; i < lecturerData.size(); i++) {
            if (x.equals(lecturerData.get(i).getUsername())) {
                return lecturerData.get(i); // If a 'Staff' with the given username is found in list, returns 'Lecturer' object      
            }   
        }
        return null; 
    }

    public static Lecturer checkLecturerName(String x) {
        for (int i = 0; i < lecturerData.size(); i++) {
            if (x.equals(lecturerData.get(i).getName())) {
                return lecturerData.get(i); // If a 'Staff' with the given username is found in list, returns 'Lecturer' object      
            }   
        }
        return null; 
    }

    public static Project checkProject(String x) {
        for (int i = 0; i < projectData.size(); i++) {
            if (x.equals(projectData.get(i).getProjectId())) {
                return projectData.get(i); // If a 'project' with the given projectID is found in list, returns 'Project' object      
            }   
        }
        return null; 
    }

    
    // Method to check if a username already exists in admin or lecturer list
    public static boolean isUsernameExists(String username) {
        for (Admin admin : adminData) {
            if (admin.getUsername().equals(username)) {
                return true;
            }
        }

        for (Lecturer lecturer : lecturerData) {
            if (lecturer.getUsername().equals(username)) {
                return true;
            }
        }

        return false;
    }
    
    
    static ArrayList<Lecturer> projMgrData = new ArrayList<Lecturer>();   
    public static void filterProjMgr(){
        for(Lecturer lecturer : lecturerData) {
            if(lecturer.getSecondaryRole().equals("Project Manager")){
                projMgrData.add(lecturer);
            }
        }
    
    }
    
    static ArrayList<Lecturer> lecturerDataExcludePM = new ArrayList<Lecturer>();   
    public static void removePMData(){
        for(Lecturer lecturer : lecturerData) {
            if(!lecturer.getSecondaryRole().equals("Project Manager")){
                lecturerDataExcludePM.add(lecturer);
            }
        }
    }
    
    public static boolean isProjectExists(String studentID, String assessmentType) {
        for (Project project : projectData) {
            if (project.getStudentId().equals(studentID) && project.getAssessmentType().equals(assessmentType)) {
                return true;
            }
        }
        return false;
    }
    
    public static Student getStudByID(String x) {
        for (int i = 0; i < studentData.size(); i++) {
            if (x.equals(studentData.get(i).getId())) {
                return studentData.get(i); // If a 'Student' with the given username is found in list, returns 'Student' object      
            }   
        }
        return null; 
    }
    

    public static Lecturer getLectureByID(String x) {
        for (int i = 0; i < lecturerData.size(); i++) {
            if (x.equals(lecturerData.get(i).getId())) {
                return lecturerData.get(i); // If a 'Student' with the given username is found in list, returns 'Student' object      
            }   
        }
        return null; 
    }
    
            // Method to fetch lecturer name by ID
    public static String getLecturerNameById(String lecturerId) {
        for (Lecturer lecturer : lecturerData) {
            if (lecturer.getId().equals(lecturerId)) {
                return lecturer.getName();
            }
        }
        return null;
    }
}

