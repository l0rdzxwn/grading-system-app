/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.evaluenet.admin;
import com.evaluenet.admin.student_management.StudentAdd;
import com.evaluenet.admin.subject_management.SubjectAdd;
import com.evaluenet.login.LoginUI;
import com.evaluenet.models.Student;
import com.evaluenet.services.AdminServices;
import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import java.util.List;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;


/**
 *
 * @author PC
 */
public class Admin extends javax.swing.JFrame {
    
    public Admin(String val) {
        initComponents();
       this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
       displayData(studentTable);
        adminTitle.setText(val);
    }
    
    AdminServices services = new AdminServices();
    
    private void displayData(JTable table){
        List<Student> student = services.fetchStudents();
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);
        for(Student stud: student){
           Object[] row = new Object[4];
           row[0] = stud.getLrn();
           row[1] = stud.getName();
           row[2] = stud.getStrand();
           row[3] = stud.getSectionAssigned() == null ? "No Available Data" : stud.getSectionAssigned(); 
           model.addRow(row);
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel32 = new javax.swing.JLabel();
        TopPanel = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        SidePanel = new javax.swing.JPanel();
        homeBtn = new javax.swing.JButton();
        jButton11 = new javax.swing.JButton();
        jPanel7 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        adminTitle = new javax.swing.JLabel();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        subjectAnalyticsPanel = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        numInactiveStatus = new javax.swing.JLabel();
        studentsAnalyticsPanel = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        numActiveStatus = new javax.swing.JLabel();
        classAnalyticsPanel = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        numTch = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        classTable = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        studentTable = new javax.swing.JTable();
        jScrollPane3 = new javax.swing.JScrollPane();
        subjectTable = new javax.swing.JTable();

        jLabel32.setFont(new java.awt.Font("Tw Cen MT", 1, 18)); // NOI18N
        jLabel32.setText("STUDENTS");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                formWindowClosing(evt);
            }
        });
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        TopPanel.setBackground(new java.awt.Color(0, 108, 72));
        TopPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel8.setFont(new java.awt.Font("Poppins SemiBold", 1, 24)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Admin Dashboard");
        TopPanel.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 20, 320, 30));

        getContentPane().add(TopPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1280, 70));

        SidePanel.setBackground(new java.awt.Color(0, 153, 102));
        SidePanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        homeBtn.setBackground(new java.awt.Color(0, 153, 102));
        homeBtn.setFont(new java.awt.Font("Poppins", 0, 18)); // NOI18N
        homeBtn.setForeground(new java.awt.Color(255, 255, 255));
        homeBtn.setText("HOME");
        homeBtn.setBorder(null);
        homeBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                homeBtnActionPerformed(evt);
            }
        });
        SidePanel.add(homeBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 200, 270, 90));

        jButton11.setBackground(new java.awt.Color(0, 108, 72));
        jButton11.setFont(new java.awt.Font("Poppins", 1, 18)); // NOI18N
        jButton11.setForeground(new java.awt.Color(255, 255, 255));
        jButton11.setText("LOG OUT");
        jButton11.setBorder(null);
        jButton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton11ActionPerformed(evt);
            }
        });
        SidePanel.add(jButton11, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 740, 250, 55));

        jPanel7.setBackground(new java.awt.Color(0, 153, 102));
        jPanel7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(242, 242, 242), 2));
        jPanel7.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel11.setFont(new java.awt.Font("Poppins ExtraBold", 1, 24)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("School Admin");
        jPanel7.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 60, 240, 30));

        adminTitle.setFont(new java.awt.Font("Poppins Medium", 0, 18)); // NOI18N
        adminTitle.setForeground(new java.awt.Color(255, 255, 255));
        adminTitle.setText("LORD ZIERWIN BALAJADIA");
        jPanel7.add(adminTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 30, 240, 30));

        SidePanel.add(jPanel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 70, 300, 120));

        jButton3.setBackground(new java.awt.Color(0, 153, 102));
        jButton3.setFont(new java.awt.Font("Poppins", 0, 18)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setText("CLASSES");
        jButton3.setBorder(null);
        jButton3.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                jButton3MouseDragged(evt);
            }
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                jButton3MouseMoved(evt);
            }
        });
        jButton3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton3MouseClicked(evt);
            }
        });
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        SidePanel.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 300, 270, 90));

        jButton4.setBackground(new java.awt.Color(0, 153, 102));
        jButton4.setFont(new java.awt.Font("Poppins", 0, 18)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setText("STUDENTS");
        jButton4.setBorder(null);
        jButton4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton4MouseClicked(evt);
            }
        });
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        SidePanel.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 400, 270, 90));

        jButton2.setBackground(new java.awt.Color(0, 153, 102));
        jButton2.setFont(new java.awt.Font("Poppins", 0, 18)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("SUBJECTS");
        jButton2.setBorder(null);
        jButton2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton2MouseClicked(evt);
            }
        });
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        SidePanel.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 510, 270, 90));

        getContentPane().add(SidePanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 870));

        subjectAnalyticsPanel.setBackground(new java.awt.Color(0, 153, 102));

        jLabel12.setFont(new java.awt.Font("Poppins Medium", 0, 18)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setText("Total Subjects");

        numInactiveStatus.setFont(new java.awt.Font("Poppins Medium", 1, 28)); // NOI18N
        numInactiveStatus.setForeground(new java.awt.Color(255, 255, 255));
        numInactiveStatus.setText("65");

        javax.swing.GroupLayout subjectAnalyticsPanelLayout = new javax.swing.GroupLayout(subjectAnalyticsPanel);
        subjectAnalyticsPanel.setLayout(subjectAnalyticsPanelLayout);
        subjectAnalyticsPanelLayout.setHorizontalGroup(
            subjectAnalyticsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(subjectAnalyticsPanelLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(subjectAnalyticsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel12)
                    .addComponent(numInactiveStatus))
                .addGap(145, 145, 145))
        );
        subjectAnalyticsPanelLayout.setVerticalGroup(
            subjectAnalyticsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(subjectAnalyticsPanelLayout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addComponent(jLabel12)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(numInactiveStatus)
                .addContainerGap())
        );

        getContentPane().add(subjectAnalyticsPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(930, 100, 290, -1));

        studentsAnalyticsPanel.setBackground(new java.awt.Color(0, 153, 102));

        jLabel2.setFont(new java.awt.Font("Poppins Medium", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Total Students");

        numActiveStatus.setFont(new java.awt.Font("Poppins Medium", 1, 28)); // NOI18N
        numActiveStatus.setForeground(new java.awt.Color(255, 255, 255));
        numActiveStatus.setText("45");

        javax.swing.GroupLayout studentsAnalyticsPanelLayout = new javax.swing.GroupLayout(studentsAnalyticsPanel);
        studentsAnalyticsPanel.setLayout(studentsAnalyticsPanelLayout);
        studentsAnalyticsPanelLayout.setHorizontalGroup(
            studentsAnalyticsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(studentsAnalyticsPanelLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(studentsAnalyticsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(numActiveStatus))
                .addGap(154, 154, 154))
        );
        studentsAnalyticsPanelLayout.setVerticalGroup(
            studentsAnalyticsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(studentsAnalyticsPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(numActiveStatus)
                .addContainerGap())
        );

        getContentPane().add(studentsAnalyticsPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 100, 290, -1));

        classAnalyticsPanel.setBackground(new java.awt.Color(0, 153, 102));

        jLabel3.setFont(new java.awt.Font("Poppins Medium", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Total Class");

        numTch.setFont(new java.awt.Font("Poppins Medium", 1, 28)); // NOI18N
        numTch.setForeground(new java.awt.Color(255, 255, 255));
        numTch.setText("34");

        javax.swing.GroupLayout classAnalyticsPanelLayout = new javax.swing.GroupLayout(classAnalyticsPanel);
        classAnalyticsPanel.setLayout(classAnalyticsPanelLayout);
        classAnalyticsPanelLayout.setHorizontalGroup(
            classAnalyticsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(classAnalyticsPanelLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(classAnalyticsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(numTch))
                .addGap(87, 87, 87))
        );
        classAnalyticsPanelLayout.setVerticalGroup(
            classAnalyticsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(classAnalyticsPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3)
                .addGap(5, 5, 5)
                .addComponent(numTch)
                .addContainerGap())
        );

        getContentPane().add(classAnalyticsPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 100, 280, -1));

        classTable.setAutoCreateRowSorter(true);
        classTable.setFont(new java.awt.Font("Poppins Medium", 0, 12)); // NOI18N
        classTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Section Name", "Strand", "Adviser"
            }
        ));
        jScrollPane1.setViewportView(classTable);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 200, 430, 300));

        studentTable.setAutoCreateRowSorter(true);
        studentTable.setFont(new java.awt.Font("Poppins Medium", 0, 12)); // NOI18N
        studentTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "LRN", "Student Name", "Strand", "Section"
            }
        ));
        jScrollPane2.setViewportView(studentTable);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 510, 880, 330));

        subjectTable.setAutoCreateRowSorter(true);
        subjectTable.setFont(new java.awt.Font("Poppins Medium", 0, 12)); // NOI18N
        subjectTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Subject Name", "Assigned Section", "Assigned Teacher"
            }
        ));
        jScrollPane3.setViewportView(subjectTable);

        getContentPane().add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 200, 440, 300));

        setSize(new java.awt.Dimension(1296, 880));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
        // TODO add your handling code here:
        int closeApp = JOptionPane.showConfirmDialog(this, "Are you sure you want to Exit?", "Exit Confirmation", JOptionPane.YES_NO_OPTION);
                    if(closeApp == JOptionPane.YES_OPTION) {
                            dispose();
                        } 
    }//GEN-LAST:event_formWindowClosing

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
       
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton4MouseClicked
        String adminName = adminTitle.getText();
        
        StudentAdd sa = new StudentAdd(adminName);
        
        sa.setVisible(true);
        
    }//GEN-LAST:event_jButton4MouseClicked

    private void jButton2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton2MouseClicked
        String adminName = adminTitle.getText();
        
        SubjectAdd sa = new SubjectAdd(adminName);
        sa.setVisible(true);
        
          
    }//GEN-LAST:event_jButton2MouseClicked

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed

    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton3MouseClicked
       

    }//GEN-LAST:event_jButton3MouseClicked

    private void jButton3MouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton3MouseMoved

    }//GEN-LAST:event_jButton3MouseMoved

    private void jButton3MouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton3MouseDragged

    }//GEN-LAST:event_jButton3MouseDragged

    private void homeBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_homeBtnActionPerformed
        
    }//GEN-LAST:event_homeBtnActionPerformed

    private void jButton11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton11ActionPerformed
        LoginUI l1 = new LoginUI();
        int answer = JOptionPane.showConfirmDialog(this, "Are you sure you want to log out?","Logout Confirmation", JOptionPane.YES_NO_OPTION);
        if(answer == JOptionPane.YES_OPTION){
            dispose();
            l1.setVisible(true);
        }
    }//GEN-LAST:event_jButton11ActionPerformed

    
     
     public static void launch(String val) {
        Admin tl = new Admin(val);
        tl.setVisible(true);
    }
    public static void main(String args[]) {
       
       System.setProperty("flatlaf.useNativeLibrary", "false");
        FlatLightLaf.setup();
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                launch("");
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel SidePanel;
    private javax.swing.JPanel TopPanel;
    private javax.swing.JLabel adminTitle;
    private javax.swing.JPanel classAnalyticsPanel;
    private javax.swing.JTable classTable;
    private javax.swing.JButton homeBtn;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel numActiveStatus;
    private javax.swing.JLabel numInactiveStatus;
    private javax.swing.JLabel numTch;
    private javax.swing.JTable studentTable;
    private javax.swing.JPanel studentsAnalyticsPanel;
    private javax.swing.JPanel subjectAnalyticsPanel;
    private javax.swing.JTable subjectTable;
    // End of variables declaration//GEN-END:variables
}
