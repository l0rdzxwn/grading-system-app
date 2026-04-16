/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.evaluenet.admin.schedule_management;

import com.evaluenet.admin.subject_management.*;
import com.evaluenet.admin.class_management.ClassForm;
import com.evaluenet.services.AdminServices;
import java.awt.event.KeyEvent;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import com.evaluenet.models.Section;
import com.evaluenet.models.Teacher;
import com.evaluenet.services.TeacherServices;

/**
 *
 * @author lordz
 */
public class ScheduleForm extends javax.swing.JFrame {

    /**
     * Creates new form SubjectForm
     */
    public ScheduleForm(String val) {
        initComponents();
        adminName.setText(val);
        fetchTeacher();
        fetchSubject();
        this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
    }

Connection conn;
AdminServices service = new AdminServices();
TeacherServices tchService = new TeacherServices();
DefaultComboBoxModel<String> secModel = new DefaultComboBoxModel<>();
DefaultComboBoxModel<String> subModel = new DefaultComboBoxModel<>();
DefaultComboBoxModel<String> tcModel = new DefaultComboBoxModel<>();
    

public void defaultConfig(){
    strandField.setEnabled(false);
    sectionField.setEnabled(false);
    teacherName.setEnabled(false);
}

public void fetchSubject(){
    List<String> subjects = service.fetchSubjects();
    subModel.addElement("Choose:");
    for(String subject: subjects){
        subModel.addElement(subject);
    } 
}

public void fetchSection(String strand){
    List<Section> sections = service.fetchSections(strand);
    secModel.removeAllElements();
    secModel.addElement("Choose:");
    for(Section section: sections){
        secModel.addElement(section.getName());
    } 
}

public void fetchTeacher(){
    List<Teacher> teachers = tchService.fetchTeachers();
    tcModel.addElement("Choose:");
    for(Teacher teacher: teachers){
        tcModel.addElement(teacher.getName());
    }
    
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        submitBtn = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jButton4 = new javax.swing.JButton();
        subjectField = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        sectionField = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        teacherName = new javax.swing.JComboBox<>();
        jButton2 = new javax.swing.JButton();
        adminName = new javax.swing.JLabel();
        adminTitle1 = new javax.swing.JLabel();
        strandField = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                formWindowClosing(evt);
            }
        });
        getContentPane().setLayout(null);

        jLabel1.setFont(new java.awt.Font("Tw Cen MT", 1, 18)); // NOI18N
        jLabel1.setText("CHOOSE A SUBJECT:");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(330, 270, 160, 21);

        jLabel2.setFont(new java.awt.Font("Tw Cen MT", 1, 18)); // NOI18N
        jLabel2.setText("CHOOSE STRAND:");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(520, 270, 140, 21);

        submitBtn.setBackground(new java.awt.Color(204, 255, 204));
        submitBtn.setFont(new java.awt.Font("Tw Cen MT", 1, 18)); // NOI18N
        submitBtn.setText("Submit");
        submitBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                submitBtnActionPerformed(evt);
            }
        });
        getContentPane().add(submitBtn);
        submitBtn.setBounds(690, 370, 140, 40);

        jLabel5.setFont(new java.awt.Font("Tw Cen MT", 1, 48)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 102, 51));
        jLabel5.setText("CREATE SCHEDULE");
        getContentPane().add(jLabel5);
        jLabel5.setBounds(470, 150, 680, 54);

        jButton4.setBackground(new java.awt.Color(204, 255, 204));
        jButton4.setFont(new java.awt.Font("Tw Cen MT", 1, 18)); // NOI18N
        jButton4.setText("Back");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton4);
        jButton4.setBounds(520, 370, 140, 40);

        subjectField.setModel(subModel);
        subjectField.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                subjectFieldMouseClicked(evt);
            }
        });
        subjectField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                subjectFieldActionPerformed(evt);
            }
        });
        subjectField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                subjectFieldKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                subjectFieldKeyTyped(evt);
            }
        });
        getContentPane().add(subjectField);
        subjectField.setBounds(330, 300, 160, 50);

        jLabel3.setFont(new java.awt.Font("Tw Cen MT", 1, 18)); // NOI18N
        jLabel3.setText("ASSIGN SECTION:");
        getContentPane().add(jLabel3);
        jLabel3.setBounds(690, 270, 143, 21);

        sectionField.setModel(secModel);
        sectionField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sectionFieldActionPerformed(evt);
            }
        });
        sectionField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                sectionFieldKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                sectionFieldKeyTyped(evt);
            }
        });
        getContentPane().add(sectionField);
        sectionField.setBounds(690, 300, 143, 50);

        jLabel6.setFont(new java.awt.Font("Tw Cen MT", 1, 18)); // NOI18N
        jLabel6.setText("ASSIGN TEACHER:");
        getContentPane().add(jLabel6);
        jLabel6.setBounds(860, 270, 143, 21);

        teacherName.setModel(tcModel);
        teacherName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                teacherNameActionPerformed(evt);
            }
        });
        teacherName.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                teacherNameKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                teacherNameKeyTyped(evt);
            }
        });
        getContentPane().add(teacherName);
        teacherName.setBounds(860, 300, 143, 50);

        jButton2.setBackground(new java.awt.Color(204, 255, 204));
        jButton2.setFont(new java.awt.Font("Tw Cen MT", 1, 18)); // NOI18N
        jButton2.setText("LOG OUT");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton2);
        jButton2.setBounds(1100, 50, 110, 40);

        adminName.setFont(new java.awt.Font("Tw Cen MT", 1, 20)); // NOI18N
        adminName.setText("Admin!");
        getContentPane().add(adminName);
        adminName.setBounds(250, 50, 150, 20);

        adminTitle1.setFont(new java.awt.Font("Tw Cen MT", 1, 20)); // NOI18N
        adminTitle1.setText("Welcome,");
        getContentPane().add(adminTitle1);
        adminTitle1.setBounds(160, 50, 90, 20);

        strandField.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Choose:","ICT", "HE", "ABM", "GAS" }));
        strandField.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                strandFieldMouseClicked(evt);
            }
        });
        strandField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                strandFieldActionPerformed(evt);
            }
        });
        strandField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                strandFieldKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                strandFieldKeyTyped(evt);
            }
        });
        getContentPane().add(strandField);
        strandField.setBounds(520, 300, 143, 50);

        setSize(new java.awt.Dimension(1296, 808));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void submitBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_submitBtnActionPerformed
        if(subjectField.getSelectedIndex() == 0 || sectionField.getSelectedIndex() == 0 || teacherName.getSelectedIndex() == 0){
            JOptionPane.showMessageDialog(null, "Please choose a proper value.");
        }else{
            service.insertSchedule((String) subjectField.getSelectedItem(), (String) sectionField.getSelectedItem(), (String) teacherName.getSelectedItem());
        }
        
    }//GEN-LAST:event_submitBtnActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        SubjectAdd sa = new SubjectAdd(adminName.getText());
        sa.setVisible(true);
        
        this.setVisible(false);
    }//GEN-LAST:event_jButton4ActionPerformed

    private void subjectFieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_subjectFieldKeyTyped
        
    }//GEN-LAST:event_subjectFieldKeyTyped

    private void subjectFieldKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_subjectFieldKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){      
            submitBtn.doClick();
     }
    }//GEN-LAST:event_subjectFieldKeyPressed

    private void sectionFieldKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_sectionFieldKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_sectionFieldKeyPressed

    private void sectionFieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_sectionFieldKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_sectionFieldKeyTyped

    private void teacherNameKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_teacherNameKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_teacherNameKeyPressed

    private void teacherNameKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_teacherNameKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_teacherNameKeyTyped

    private void subjectFieldMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_subjectFieldMouseClicked
        
    }//GEN-LAST:event_subjectFieldMouseClicked

    private void subjectFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_subjectFieldActionPerformed
        
    }//GEN-LAST:event_subjectFieldActionPerformed

    private void teacherNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_teacherNameActionPerformed
        
    }//GEN-LAST:event_teacherNameActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
       int response = JOptionPane.showConfirmDialog(this,"Are you sure you want to Exit?","Exit Confirmation",JOptionPane.YES_NO_OPTION);
            if(response == JOptionPane.YES_OPTION){
                dispose();
            }
    }//GEN-LAST:event_formWindowClosing

    private void sectionFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sectionFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_sectionFieldActionPerformed

    private void strandFieldMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_strandFieldMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_strandFieldMouseClicked

    private void strandFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_strandFieldActionPerformed
        fetchSection((String) strandField.getSelectedItem());
    }//GEN-LAST:event_strandFieldActionPerformed

    private void strandFieldKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_strandFieldKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_strandFieldKeyPressed

    private void strandFieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_strandFieldKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_strandFieldKeyTyped
    
    
    
    
    
    
    public void getVal(){
    String chooseStrand = (String) subjectField.getSelectedItem();    
            sectionField.removeAllItems();
    
    if(chooseStrand.equals("ICT")){
            try {
                String ictStrand = "SELECT SctnName FROM ictsections";
                PreparedStatement getICT = conn.prepareStatement(ictStrand);
                ResultSet getSection = getICT.executeQuery();
                    
                while(getSection.next()){
                    String secVal = getSection.getString("SctnName");
                    secModel.addElement(secVal);
                }
                
            } catch (SQLException ex) {
                Logger.getLogger(ClassForm.class.getName()).log(Level.SEVERE, null, ex);
            }
        }else if(chooseStrand.equals("HE") ){
            try {
                String heStrand = "SELECT SctnName FROM hesections";      //Change strand
                PreparedStatement getHE = conn.prepareStatement(heStrand); //Change strand
                ResultSet getSection = getHE.executeQuery();               //Change strand    
                    
                while(getSection.next()){
                    String secVal = getSection.getString("SctnName");
                    secModel.addElement(secVal);
                }
            } catch (SQLException ex) {
                Logger.getLogger(ClassForm.class.getName()).log(Level.SEVERE, null, ex);
            }
        }else if(chooseStrand.equals("GAS") ){
            try {
                String gasStrand = "SELECT SctnName FROM gassections";      //Change strand
                PreparedStatement getGAS = conn.prepareStatement(gasStrand); //Change strand
                ResultSet getSection = getGAS.executeQuery();               //Change strand    
                    
                while(getSection.next()){
                    String secVal = getSection.getString("SctnName");
                    secModel.addElement(secVal);
                }
            } catch (SQLException ex) {
                Logger.getLogger(ClassForm.class.getName()).log(Level.SEVERE, null, ex);
            }
        }else if(chooseStrand.equals("ABM") ){
            try {
                String abmStrand = "SELECT SctnName FROM abmsections";      //Change strand
                PreparedStatement getABM = conn.prepareStatement(abmStrand); //Change strand
                ResultSet getSection = getABM.executeQuery();               //Change strand    
                    
                while(getSection.next()){
                    String secVal = getSection.getString("SctnName");
                    secModel.addElement(secVal);
                }
            } catch (SQLException ex) {
                Logger.getLogger(ClassForm.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
    
 
    public static void launch(String name) {
        ScheduleForm tl = new ScheduleForm(name);
         // Set the sub value if needed
        tl.setVisible(true);
    }
    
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
            java.util.logging.Logger.getLogger(ScheduleForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ScheduleForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ScheduleForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ScheduleForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                launch("");
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JLabel adminName;
    public javax.swing.JLabel adminTitle1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JComboBox<String> sectionField;
    private javax.swing.JComboBox<String> strandField;
    private javax.swing.JComboBox<String> subjectField;
    private javax.swing.JButton submitBtn;
    private javax.swing.JComboBox<String> teacherName;
    // End of variables declaration//GEN-END:variables
}
