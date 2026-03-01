/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.evaluenet.repository;

import com.evaluenet.models.Student;
import com.evaluenet.services.DatabaseService;
import java.lang.System.Logger;
import java.lang.System.Logger.Level;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;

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
    
    
    
    
    
}
