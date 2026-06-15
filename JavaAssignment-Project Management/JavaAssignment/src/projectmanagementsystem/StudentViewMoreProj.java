/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package projectmanagementsystem;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import static projectmanagementsystem.PMViewProjectDetails.projectID;

/**
 *
 * @author Jee
 */
public class StudentViewMoreProj extends javax.swing.JFrame {

    /**
     * Creates new form StudentViewMoreProj
     */
    public StudentViewMoreProj() {
        initComponents();
        getStuProject();
        greetStudent();
    }
    
    private void greetStudent(){
        intakeID.setText("Welcome," + StudentMainPage.login.getIntake_ID()+"!");
    }
    
    private void getStuProject() {
    // Clear existing rows
    DefaultTableModel model = (DefaultTableModel) projTBL.getModel();
    model.setRowCount(0);
    
    // Get the logged-in student's ID
    String studentId = StudentMainPage.login.getId();
    
    // Check if the user is logged in
        if (studentId != null && !studentId.isEmpty()) {
            // Iterate through projectData to find projects assigned to the logged-in student
            for (Project project : DataIO.projectData) {
                if (project.getStudentId().equals(studentId)) {
                    // Retrieve supervisor's name
                    String supervisorName = DataIO.getLectureByID(project.getSupervisorId()).getName(); 

                    // Add project details to the table model
                    model.addRow(new Object[]{
                        project.getProjectId(),
                        StudentMainPage.login.getName(), // Assuming this is the student's name
                        supervisorName,
                        project.getAssessmentType(),
                        project.getDateOfDeadline(),
                        project.getSecondMarkerGrade(),
                        "Turn in"
                    });
                }
            }
        } else {
            // Handle case where user is not logged in
            // You can display an error message or take appropriate action
        }
    }
    
    
    private void deleteProjectFile(String projectId) {
        // Retrieve the project file path from DataIO
        String projectFilePath = DataIO.checkProject(projectId).getFilePath();
        File fileToDelete = new File(projectFilePath);

        if (fileToDelete.exists()) {
            if (fileToDelete.delete()) {
                JOptionPane.showMessageDialog(this, "Project file deleted successfully.");
                refreshProjectTable();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete the project file.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "File does not exist.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void handleDeleteProject(String projectId) {
        int confirm = JOptionPane.showConfirmDialog(this, "Do you want to delete this project file?", "Delete Confirmation", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            deleteProjectFile(projectId);
        }
    }
    
    private void refreshProjectTable() {
        // Clear existing rows
        DefaultTableModel model = (DefaultTableModel) projTBL.getModel();
        model.setRowCount(0);

        // Reload projects assigned to the logged-in student
        getStuProject();
    }
    
    private String selectProjectFile(String projectID1){
        String projectPath = DataIO.checkProject(projectID).getFilePath();

        int option = JOptionPane.showConfirmDialog(this, "Do you want to upload a project file?", "File Confirmation", 
                JOptionPane.YES_NO_OPTION);
        if (option == JOptionPane.YES_OPTION) {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Please choose a project file");
            int result = fileChooser.showOpenDialog(this);
            if (result == JFileChooser.APPROVE_OPTION) {
                File selectedFile = fileChooser.getSelectedFile();
                String rootDirectory = System.getProperty("user.dir"); // Get the root directory of the project
                File destinationDir = new File(rootDirectory + File.separator + "src" + File.separator + "projectFile");

                try {
                    // Check if the file already exists in the destination directory
                    File destinationFile = new File(destinationDir, selectedFile.getName());
                    if (destinationFile.exists()) {
                        // Ask for confirmation to overwrite the existing file
                        int overwriteOption = JOptionPane.showConfirmDialog(this, "A file with the same name already exists. Do you want to overwrite it?", "File Overwrite Confirmation", JOptionPane.YES_NO_OPTION);
                        if (overwriteOption != JOptionPane.YES_OPTION) {
                            // If not confirmed, return the original file path
                            return projectPath;
                        }
                    }

                    // Copy the selected file to the destination directory
                    Path sourcePath = selectedFile.toPath();
                    Path destinationPath = destinationFile.toPath();
                    Files.copy(sourcePath, destinationPath, StandardCopyOption.REPLACE_EXISTING);

                    // Set the project file path to the destination path
                    projectPath = destinationPath.toString();
                    JOptionPane.showMessageDialog(null, "Project File uploaded succesfully.");
                } catch (IOException ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(this, "Failed to copy the file.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }   

       } else {
           JOptionPane.showMessageDialog(this, "The original path will be used", "File Information", 
                   JOptionPane.INFORMATION_MESSAGE);
        }
        return projectPath;
    }
    
    
   

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jFrame1 = new javax.swing.JFrame();
        jPanel3 = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        Dashboard1 = new rojeru_san.complementos.RSButtonPane();
        dashboardBtn = new javax.swing.JLabel();
        returnBtn = new javax.swing.JLabel();
        PresentPg = new javax.swing.JLabel();
        ProjecPg = new javax.swing.JLabel();
        returnBtn1 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        stuName = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        projTBL = new rojeru_san.complementos.RSTableMetro();
        intakeID = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        StuName = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();

        javax.swing.GroupLayout jFrame1Layout = new javax.swing.GroupLayout(jFrame1.getContentPane());
        jFrame1.getContentPane().setLayout(jFrame1Layout);
        jFrame1Layout.setHorizontalGroup(
            jFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        jFrame1Layout.setVerticalGroup(
            jFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(48, 166, 230));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel14.setFont(new java.awt.Font("STZhongsong", 1, 30)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/Graduation Cap_2.png"))); // NOI18N
        jLabel14.setText("AGH");
        jPanel3.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, 150, -1));

        Dashboard1.setToolTipText("");
        Dashboard1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        dashboardBtn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        dashboardBtn.setForeground(new java.awt.Color(255, 255, 255));
        dashboardBtn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        dashboardBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/Dashboard Layout_5.png"))); // NOI18N
        dashboardBtn.setText("Dashboard");
        dashboardBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                dashboardBtnMouseClicked(evt);
            }
        });
        Dashboard1.add(dashboardBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 172, 40));

        jPanel3.add(Dashboard1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 110, 240, -1));

        returnBtn.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        returnBtn.setForeground(new java.awt.Color(255, 255, 255));
        returnBtn.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        returnBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/Go Back_6.png"))); // NOI18N
        returnBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                returnBtnMouseClicked(evt);
            }
        });
        jPanel3.add(returnBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 30, 60, 40));

        PresentPg.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        PresentPg.setForeground(new java.awt.Color(255, 255, 255));
        PresentPg.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/Add properties_1.png"))); // NOI18N
        PresentPg.setText("Presentation Slot");
        PresentPg.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                PresentPgMouseClicked(evt);
            }
        });
        jPanel3.add(PresentPg, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 210, 190, 47));

        ProjecPg.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        ProjecPg.setForeground(new java.awt.Color(255, 255, 255));
        ProjecPg.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/Eye_2.png"))); // NOI18N
        ProjecPg.setText("Assessment");
        ProjecPg.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ProjecPgMouseClicked(evt);
            }
        });
        jPanel3.add(ProjecPg, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 160, 190, 47));

        returnBtn1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        returnBtn1.setForeground(new java.awt.Color(255, 255, 255));
        returnBtn1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        returnBtn1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/Go Back_6.png"))); // NOI18N
        returnBtn1.setText("Return");
        returnBtn1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                returnBtn1MouseClicked(evt);
            }
        });
        jPanel3.add(returnBtn1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 270, 190, 40));

        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 760));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        stuName.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        stuName.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        projTBL.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ProjectID", "Stu Name", "Supervisor", "AssessmentType", "Deadline", "Final Grade", "Turn In"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        projTBL.setAltoHead(30);
        projTBL.setColorBackgoundHead(new java.awt.Color(48, 166, 230));
        projTBL.setColorBordeFilas(new java.awt.Color(255, 255, 255));
        projTBL.setColorBordeHead(new java.awt.Color(48, 166, 230));
        projTBL.setColorFilasBackgound2(new java.awt.Color(255, 255, 255));
        projTBL.setColorFilasForeground1(new java.awt.Color(48, 166, 230));
        projTBL.setColorFilasForeground2(new java.awt.Color(48, 166, 230));
        projTBL.setColorSelBackgound(new java.awt.Color(48, 166, 230));
        projTBL.setFuenteFilas(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        projTBL.setFuenteFilasSelect(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        projTBL.setFuenteHead(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        projTBL.setRowHeight(25);
        projTBL.getTableHeader().setReorderingAllowed(false);
        projTBL.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                projTBLMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(projTBL);

        intakeID.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        intakeID.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        intakeID.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-knowledge-sharing-32.png"))); // NOI18N
        intakeID.setText("Intake Code");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(204, 204, 204));
        jLabel2.setText("* Should you encounter any technical difficulties or have questions regarding the submission process, feel free to reach out for assistance.");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-assignment-96.png"))); // NOI18N
        jLabel3.setText("Assessment");

        StuName.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        StuName.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        StuName.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/Student Male_4.png"))); // NOI18N
        StuName.setText("Student");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("* Marks and Grades Disclaimer");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("80 - 100           A+ ");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("75  -  79          A ");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("55- 59          C-");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setText("70 - 74          B+ ");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("65  -  69        B ");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel9.setText("60- 64          C+ ");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel10.setText("40 - 49      D(Fail)");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addGap(166, 166, 166)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel10, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 185, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 178, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                    .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(54, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(jLabel7)
                    .addComponent(jLabel1))
                .addGap(35, 35, 35)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(jLabel5)
                    .addComponent(jLabel6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 28, Short.MAX_VALUE)
                .addComponent(jLabel10)
                .addGap(15, 15, 15))
        );

        jButton1.setText("Delete File");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(9, 9, 9)
                        .addComponent(StuName, javax.swing.GroupLayout.PREFERRED_SIZE, 286, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 43, Short.MAX_VALUE)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 43, Short.MAX_VALUE)
                        .addComponent(intakeID, javax.swing.GroupLayout.PREFERRED_SIZE, 324, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 37, Short.MAX_VALUE)
                        .addComponent(stuName, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jScrollPane1)
                            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 246, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(452, 452, 452)
                .addComponent(jButton1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(84, 84, 84)
                        .addComponent(stuName)
                        .addGap(69, 69, 69))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(StuName, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(intakeID, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel2)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 343, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton1)
                .addGap(1, 1, 1)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 0, 1080, 760));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void dashboardBtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dashboardBtnMouseClicked
        dispose();
        StudentMainPage stuboard = new StudentMainPage();
        stuboard.setVisible(true);
    }//GEN-LAST:event_dashboardBtnMouseClicked

    private void returnBtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_returnBtnMouseClicked
        dispose();
        StuAssessment back = new StuAssessment();
        back.setVisible(true);
    }//GEN-LAST:event_returnBtnMouseClicked

    private void projTBLMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_projTBLMouseClicked
    // TODO add your handling code here:
        DefaultTableModel model = (DefaultTableModel) projTBL.getModel();
        int rowIndex = projTBL.getSelectedRow();

        // Convert the view index to model index
        int modelIndex = projTBL.convertRowIndexToModel(rowIndex);
        int columnIndex = projTBL.getSelectedColumn();

        if (columnIndex == 6) { // Check if "Details" column is clicked in the last row
        String projectID = model.getValueAt(modelIndex, 0).toString();
        PMViewProjectDetails.projectID = projectID;
        dispose();
        String filePath = selectProjectFile(projectID); // Call the method to select the project file
        Project found = DataIO.checkProject(projectID);
        found.setFilePath(filePath);        
        DataIO.writeProject();
        StudentViewMoreProj viewMore = new StudentViewMoreProj();
        viewMore.setVisible(true);
}
    }//GEN-LAST:event_projTBLMouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        int selectedRow = projTBL.getSelectedRow();
    if (selectedRow != -1) {
        DefaultTableModel model = (DefaultTableModel) projTBL.getModel();
        String projectId = (String) model.getValueAt(selectedRow, 0); // Assuming project ID is in the first column
        handleDeleteProject(projectId);
    } else {
        JOptionPane.showMessageDialog(this, "Please select a project to delete.", "No Project Selected", JOptionPane.WARNING_MESSAGE);
    }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void PresentPgMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PresentPgMouseClicked
        dispose();
        StuPresentationSlot studentPre = new StuPresentationSlot();
        studentPre.setVisible(true);
    }//GEN-LAST:event_PresentPgMouseClicked

    private void ProjecPgMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ProjecPgMouseClicked
        dispose();
        StuAssessment assessment = new StuAssessment();
        assessment.setVisible(true);
    }//GEN-LAST:event_ProjecPgMouseClicked

    private void returnBtn1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_returnBtn1MouseClicked
        dispose();
        StudentMainPage MainPage = new StudentMainPage();
        MainPage.setVisible(true);
    }//GEN-LAST:event_returnBtn1MouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(StudentViewMoreProj.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(StudentViewMoreProj.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(StudentViewMoreProj.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(StudentViewMoreProj.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new StudentViewMoreProj().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private rojeru_san.complementos.RSButtonPane Dashboard1;
    private javax.swing.JLabel PresentPg;
    private javax.swing.JLabel ProjecPg;
    private javax.swing.JLabel StuName;
    private javax.swing.JLabel dashboardBtn;
    private javax.swing.JLabel intakeID;
    private javax.swing.JButton jButton1;
    private javax.swing.JFrame jFrame1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private rojeru_san.complementos.RSTableMetro projTBL;
    private javax.swing.JLabel returnBtn;
    private javax.swing.JLabel returnBtn1;
    private javax.swing.JLabel stuName;
    // End of variables declaration//GEN-END:variables
}
