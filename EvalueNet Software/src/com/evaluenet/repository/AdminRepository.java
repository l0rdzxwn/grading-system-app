/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.evaluenet.repository;

import com.evaluenet.models.Schedule;
import com.evaluenet.models.Section;
import com.evaluenet.models.Student;
import com.evaluenet.models.Subject;
import com.evaluenet.services.DatabaseService;
import java.lang.System.Logger;
import java.lang.System.Logger.Level;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;

public class AdminRepository {
    Connection conn = DatabaseService.establishConnection();

    public List<Student> fetchStudentData(){
        List<Student> student = new ArrayList<>();
        try{
            PreparedStatement statement = conn.prepareStatement("SELECT * FROM sf1_db");
            ResultSet rs = statement.executeQuery();
            while(rs.next()){
                Student studObj = new Student(
                    rs.getString("LRN"),
                    rs.getString("NAME"),
                    rs.getString("SEX"),
                    rs.getString("BIRTHDAY"),
                    rs.getString("AGE"),
                    rs.getString("MOTHER_TONGUE"),
                    rs.getString("ETHNIC_GROUP"),
                    rs.getString("RELIGION"),
                    rs.getString("ADDRESS"),
                    rs.getString("FATHER_NAME"),
                    rs.getString("MOTHER_NAME"),
                    rs.getString("CONTACT_NUMBER"),
                    rs.getString("LEARNING_MODALITY"),
                    rs.getString("STRAND"),
                    rs.getString("Section_Assigned")
                );
                student.add(studObj);
            }
        }catch(Exception ex){
            java.util.logging.Logger.getLogger(TeacherRepository.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        return student;
    }
    
    public void insertSubject(Subject subject){
        try{
            PreparedStatement statement = conn.prepareStatement("INSERT INTO subjects(Subject_Name, Assigned_Section, Assigned_Strand, Assigned_Teacher) VALUES(?,?,?,?)");
                statement.setString(1, subject.getName());
                statement.setString(2, subject.getStrand());
                statement.setString(3, subject.getSection());
                statement.setString(4, subject.getTeacher());
                statement.executeUpdate();
                JOptionPane.showMessageDialog(null, "New subject has been added successfully");
        }catch(Exception ex){
            java.util.logging.Logger.getLogger(TeacherRepository.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
    }
    
  public List<String> fetchSubjects(){
      ArrayList<String> subjects = new ArrayList<>();
      try{
          PreparedStatement statement = conn.prepareStatement("SELECT Subject_Name FROM subjects");
          ResultSet result = statement.executeQuery();
          while(result.next()){
              subjects.add(result.getString("Subject_Name"));
          }
      }catch(Exception ex){
            java.util.logging.Logger.getLogger(TeacherRepository.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
      }
      return subjects;
  }
  
  public List<Section> fetchSections(String strand){
      ArrayList<Section> sections = new ArrayList<>();
      try{
          PreparedStatement statement = conn.prepareStatement("SELECT Section_Name, Strand_Code FROM sections WHERE Strand_Code = ?");
            statement.setString(1, strand);
          ResultSet result = statement.executeQuery();
          while(result.next()){
              Section secObj = new Section(
                result.getString("Section_Name"),
                result.getString("Strand_Code")      
              );
              sections.add(secObj);
          }
      }catch(Exception ex){
            java.util.logging.Logger.getLogger(TeacherRepository.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
      }
      return sections;
  }
  
  public List<Integer> getID(String Subject, String Section){
        List<Integer> listID = new ArrayList<>();
      
      try{
          PreparedStatement statement = conn.prepareStatement("SELECT SubjectID FROM subjects WHERE Subject_Name = ?");
          statement.setString(1,Subject);
          ResultSet resultSubject = statement.executeQuery();
          if(resultSubject.next()){
              listID.add(resultSubject.getInt("SubjectID"));
          }
          statement.close();
      }catch(Exception ex){
            java.util.logging.Logger.getLogger(TeacherRepository.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
      }
      
      try{
          
         PreparedStatement statement = conn.prepareStatement("SELECT RowID FROM sections WHERE Section_Name = ?");
          statement.setString(1,Section);
          ResultSet resultSection = statement.executeQuery();
          if(resultSection.next()){
              listID.add(resultSection.getInt("RowID"));
          }
          
      }catch(Exception ex){
            java.util.logging.Logger.getLogger(TeacherRepository.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
      }
      return listID;
  }
  
  public void createSchedule(Schedule schedule){
      try{
          PreparedStatement statement = conn.prepareStatement("INSERT INTO schedules(SectionID,SubjectID,Assigned_Teacher) VALUES(?,?,?)");
            statement.setInt(1, schedule.getSectionID());
            statement.setInt(2, schedule.getSubjectID());
            statement.setString(3, schedule.getName());
            statement.executeUpdate();
            JOptionPane.showMessageDialog(null,"New Schedule inserted successfully!");
      }catch(Exception ex){
            java.util.logging.Logger.getLogger(TeacherRepository.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
      }
  }
  
}
