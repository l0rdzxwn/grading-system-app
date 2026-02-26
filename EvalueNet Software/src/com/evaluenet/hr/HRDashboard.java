/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.evaluenet.hr;
import com.evaluenet.login.LoginUI;
import com.evaluenet.models.Teacher;
import com.evaluenet.services.TeacherServices;
import com.formdev.flatlaf.FlatLightLaf;
import java.awt.CardLayout;
import java.util.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;


/**
 *
 * @author lordz
 */
public class HRDashboard extends javax.swing.JFrame {

    CardLayout layout;
    
    public HRDashboard(String name) {
        initComponents();
        hrName.setText(name);
        displayAnalytics();
        fetchTeachersData(tchTable);
        layout = (CardLayout) MainPanel.getLayout();
    }  
    
    TeacherServices service = new TeacherServices();
    
    private void displayAnalytics(){
        List<Integer> analytics = service.fetchAnalytics();
        numTch.setText(analytics.get(0).toString());
        numActiveStatus.setText(analytics.get(1).toString());
        numInactiveStatus.setText(analytics.get(2).toString());
    }
    
    private void fetchTeachersData(JTable table){
        List<Teacher> teachers = service.fetchTeachers();
        DefaultTableModel tchModel = (DefaultTableModel) tchTable.getModel();
        tchModel.setRowCount(0);
        for(Teacher teacher: teachers){
            List<Object> row = new ArrayList<>();
                row.add(teacher.getName());
                row.add(teacher.getSex());
                row.add(teacher.getAge());
                row.add(teacher.getEmpStatus());
                row.add(teacher.getActiveStatus());
            tchModel.addRow(row.toArray());
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jButton11 = new javax.swing.JButton();
        hrName = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        manageAccBtn1 = new javax.swing.JButton();
        homeBtn = new javax.swing.JButton();
        MainPanel = new javax.swing.JPanel();
        HomePanel = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        numInactiveStatus = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        numActiveStatus = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        numTch = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tchTable = new javax.swing.JTable();
        jButton2 = new javax.swing.JButton();
        ManageTeacherPanel = new javax.swing.JPanel();
        nameField = new javax.swing.JTextField();
        statusCB = new javax.swing.JComboBox<>();
        sexCB = new javax.swing.JComboBox<>();
        eStatusCB = new javax.swing.JComboBox<>();
        jScrollPane4 = new javax.swing.JScrollPane();
        manageTchTable = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        ageField = new javax.swing.JTextField();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jButton5 = new javax.swing.JButton();
        teacherCB = new javax.swing.JComboBox<>();
        jLabel18 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        statusCB1 = new javax.swing.JComboBox<>();
        eStatusCB2 = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        jPanel1.setBackground(new java.awt.Color(0, 108, 72));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel8.setFont(new java.awt.Font("Poppins SemiBold", 1, 24)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("HR Dashboard");
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 20, 390, 30));

        getContentPane().add(jPanel1);
        jPanel1.setBounds(0, 0, 1280, 70);

        jPanel4.setBackground(new java.awt.Color(0, 153, 102));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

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
        jPanel4.add(jButton11, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 700, 250, 55));

        hrName.setFont(new java.awt.Font("Poppins Medium", 0, 18)); // NOI18N
        hrName.setForeground(new java.awt.Color(255, 255, 255));
        hrName.setText("LORD ZIERWIN");
        jPanel4.add(hrName, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, 200, 30));

        jLabel5.setFont(new java.awt.Font("Poppins ExtraBold", 1, 24)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("HR Administrator");
        jPanel4.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 130, 240, 30));

        jPanel2.setBackground(new java.awt.Color(0, 153, 102));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(242, 242, 242), 2));
        jPanel4.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 70, 290, 120));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("IT Administrator");
        jPanel4.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 130, 220, 30));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("IT Administrator");
        jPanel4.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 130, 220, 30));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("IT Administrator");
        jPanel4.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 130, 220, 30));

        manageAccBtn1.setBackground(new java.awt.Color(0, 153, 102));
        manageAccBtn1.setFont(new java.awt.Font("Poppins", 0, 18)); // NOI18N
        manageAccBtn1.setForeground(new java.awt.Color(255, 255, 255));
        manageAccBtn1.setText("MANAGE ACCOUNTS");
        manageAccBtn1.setBorder(null);
        manageAccBtn1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                manageAccBtn1ActionPerformed(evt);
            }
        });
        jPanel4.add(manageAccBtn1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 280, 270, 90));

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
        jPanel4.add(homeBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 190, 270, 90));

        getContentPane().add(jPanel4);
        jPanel4.setBounds(0, 0, 270, 800);

        MainPanel.setLayout(new java.awt.CardLayout());

        HomePanel.setName(""); // NOI18N
        HomePanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel7.setBackground(new java.awt.Color(0, 153, 102));

        jLabel11.setFont(new java.awt.Font("Poppins Medium", 0, 18)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("Inactive Status");

        numInactiveStatus.setFont(new java.awt.Font("Poppins Medium", 1, 28)); // NOI18N
        numInactiveStatus.setForeground(new java.awt.Color(255, 255, 255));
        numInactiveStatus.setText("65");

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel11)
                    .addComponent(numInactiveStatus))
                .addGap(145, 145, 145))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addComponent(jLabel11)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(numInactiveStatus)
                .addContainerGap())
        );

        HomePanel.add(jPanel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 40, 290, -1));

        jPanel6.setBackground(new java.awt.Color(0, 153, 102));

        jLabel2.setFont(new java.awt.Font("Poppins Medium", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Active Status");

        numActiveStatus.setFont(new java.awt.Font("Poppins Medium", 1, 28)); // NOI18N
        numActiveStatus.setForeground(new java.awt.Color(255, 255, 255));
        numActiveStatus.setText("45");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(numActiveStatus))
                .addGap(154, 154, 154))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(numActiveStatus)
                .addContainerGap())
        );

        HomePanel.add(jPanel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(347, 40, 290, -1));

        jPanel3.setBackground(new java.awt.Color(0, 153, 102));

        jLabel1.setFont(new java.awt.Font("Poppins Medium", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Teacher");

        numTch.setFont(new java.awt.Font("Poppins Medium", 1, 28)); // NOI18N
        numTch.setForeground(new java.awt.Color(255, 255, 255));
        numTch.setText("34");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(numTch))
                .addGap(87, 87, 87))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(5, 5, 5)
                .addComponent(numTch)
                .addContainerGap())
        );

        HomePanel.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 40, 280, -1));

        tchTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Name", "Sex", "Age", "Employment Status", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tchTable);

        HomePanel.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(57, 145, 890, 410));

        jButton2.setBackground(new java.awt.Color(0, 153, 102));
        jButton2.setFont(new java.awt.Font("Tw Cen MT", 1, 18)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("REFRESH");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        HomePanel.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(747, 565, 200, 50));

        MainPanel.add(HomePanel, "HomeCard");

        ManageTeacherPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        ManageTeacherPanel.add(nameField, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 100, 350, 40));

        statusCB.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select student's status: ","Active", "Inactive" }));
        ManageTeacherPanel.add(statusCB, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 340, 350, 40));

        sexCB.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select a sex: ","Male", "Female" }));
        ManageTeacherPanel.add(sexCB, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 180, 150, 40));

        eStatusCB.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select an employment status: ","Part-time", "Casual", "Full-time" }));
        ManageTeacherPanel.add(eStatusCB, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 260, 350, 40));

        manageTchTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Name", "Sex", "Age", "Employment Status", "Status"
            }
        ));
        jScrollPane4.setViewportView(manageTchTable);

        ManageTeacherPanel.add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 460, 950, 240));

        jButton1.setBackground(new java.awt.Color(0, 153, 102));
        jButton1.setFont(new java.awt.Font("Tw Cen MT", 1, 18)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("UPDATE STATUS");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        ManageTeacherPanel.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 240, 180, 40));
        ManageTeacherPanel.add(ageField, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 180, 180, 40));

        jLabel22.setFont(new java.awt.Font("Tw Cen MT", 0, 18)); // NOI18N
        jLabel22.setText("STATUS: ");
        ManageTeacherPanel.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 310, 150, 30));

        jLabel23.setFont(new java.awt.Font("Tw Cen MT", 0, 18)); // NOI18N
        jLabel23.setText("AGE:");
        ManageTeacherPanel.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 150, 150, 30));

        jLabel24.setFont(new java.awt.Font("Tw Cen MT", 0, 18)); // NOI18N
        jLabel24.setText("SEX:");
        ManageTeacherPanel.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 150, 150, 30));

        jLabel25.setFont(new java.awt.Font("Tw Cen MT", 0, 18)); // NOI18N
        jLabel25.setText("TEACHER'S NAME:");
        ManageTeacherPanel.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 70, 150, 30));

        jLabel17.setFont(new java.awt.Font("Tw Cen MT", 0, 18)); // NOI18N
        jLabel17.setText("EMPLOYMENT STATUS: ");
        ManageTeacherPanel.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 230, 220, 30));

        jLabel26.setFont(new java.awt.Font("Tw Cen MT", 1, 36)); // NOI18N
        jLabel26.setForeground(new java.awt.Color(0, 108, 72));
        jLabel26.setText("ADD TEACHER");
        ManageTeacherPanel.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 20, 280, 40));

        jLabel13.setFont(new java.awt.Font("Tw Cen MT", 1, 36)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(0, 108, 72));
        jLabel13.setText("CHANGE STATUS");
        ManageTeacherPanel.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 20, 280, 40));

        jLabel14.setFont(new java.awt.Font("Tw Cen MT", 0, 18)); // NOI18N
        jLabel14.setText("TEACHER'S NAME:");
        ManageTeacherPanel.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 70, 150, 30));

        jButton5.setBackground(new java.awt.Color(0, 153, 102));
        jButton5.setFont(new java.awt.Font("Tw Cen MT", 1, 18)); // NOI18N
        jButton5.setForeground(new java.awt.Color(255, 255, 255));
        jButton5.setText("SUBMIT");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        ManageTeacherPanel.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 400, 150, 40));

        teacherCB.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {"Select teacher's name: "}));
        ManageTeacherPanel.add(teacherCB, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 100, 470, 40));

        jLabel18.setFont(new java.awt.Font("Tw Cen MT", 0, 18)); // NOI18N
        jLabel18.setText("EMPLOYMENT STATUS: ");
        ManageTeacherPanel.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 150, 220, 30));

        jLabel16.setFont(new java.awt.Font("Tw Cen MT", 0, 18)); // NOI18N
        jLabel16.setText("STATUS: ");
        ManageTeacherPanel.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 150, 100, 30));

        statusCB1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Default","Active", "Inactive" }));
        ManageTeacherPanel.add(statusCB1, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 180, 210, 40));

        eStatusCB2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Default","Part-time", "Casual", "Full-time" }));
        ManageTeacherPanel.add(eStatusCB2, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 180, 230, 40));

        MainPanel.add(ManageTeacherPanel, "manageTchCard");

        getContentPane().add(MainPanel);
        MainPanel.setBounds(280, 80, 990, 710);

        setSize(new java.awt.Dimension(1296, 808));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        fetchTeachersData(tchTable);
        JOptionPane.showMessageDialog(null,"Records had been successfully refreshed.");
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton11ActionPerformed
        LoginUI l1 = new LoginUI();
        int answer = JOptionPane.showConfirmDialog(this, "Are you sure you want to log out?","Logout Confirmation", JOptionPane.YES_NO_OPTION);
        if(answer == JOptionPane.YES_OPTION){
            dispose();
            l1.setVisible(true);
        }
    }//GEN-LAST:event_jButton11ActionPerformed

    private void manageAccBtn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_manageAccBtn1ActionPerformed
        layout.show(MainPanel,"ManageTchCard");
        fetchTeachersData(manageTchTable);
    }//GEN-LAST:event_manageAccBtn1ActionPerformed

    private void homeBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_homeBtnActionPerformed
        layout.show(MainPanel, "HomeCard");
    }//GEN-LAST:event_homeBtnActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        String name = (String) teacherCB.getSelectedItem();
        String empStatus =(String) eStatusCB2.getSelectedItem();
        String activeStatus =(String) statusCB1.getSelectedItem();

        if(teacherCB.getSelectedIndex() == 0){
            JOptionPane.showMessageDialog(null,"Please choose a proper teacher name");
            return;
        }

        service.updateStatus(name,empStatus,activeStatus);
        fetchTeachersData(manageTchTable);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        if(eStatusCB.getSelectedIndex() == 0){
            JOptionPane.showMessageDialog(null, "Please select an employment status ");
            return;
        }

        if(statusCB.getSelectedIndex() == 0){
            JOptionPane.showMessageDialog(null, "Please select whether its an active or inactive status ");
            return;
        }

        String name = nameField.getText();
        String age = ageField.getText();
        String sex = (String) sexCB.getSelectedItem();
        String empStatus = (String) eStatusCB.getSelectedItem();
        String activeStatus = (String) statusCB.getSelectedItem();

        service.createTeacher(name, age, sex, empStatus, activeStatus);
        fetchTeachersData(manageTchTable);
    }//GEN-LAST:event_jButton5ActionPerformed

    public static void launch(String HRname) {
        HRDashboard tl = new HRDashboard(HRname);
         // Set the sub value if needed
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
    private javax.swing.JPanel HomePanel;
    private javax.swing.JPanel MainPanel;
    private javax.swing.JPanel ManageTeacherPanel;
    private javax.swing.JTextField ageField;
    private javax.swing.JComboBox<String> eStatusCB;
    private javax.swing.JComboBox<String> eStatusCB2;
    private javax.swing.JButton homeBtn;
    private javax.swing.JLabel hrName;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JButton manageAccBtn1;
    private javax.swing.JTable manageTchTable;
    private javax.swing.JTextField nameField;
    private javax.swing.JLabel numActiveStatus;
    private javax.swing.JLabel numInactiveStatus;
    private javax.swing.JLabel numTch;
    private javax.swing.JComboBox<String> sexCB;
    private javax.swing.JComboBox<String> statusCB;
    private javax.swing.JComboBox<String> statusCB1;
    private javax.swing.JTable tchTable;
    private javax.swing.JComboBox<String> teacherCB;
    // End of variables declaration//GEN-END:variables
}
