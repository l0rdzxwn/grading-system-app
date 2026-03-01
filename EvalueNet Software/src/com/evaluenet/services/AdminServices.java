/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.evaluenet.services;

import com.evaluenet.models.Student;
import com.evaluenet.repository.AdminRepository;
import java.util.List;

/**
 *
 * @author lordz
 */
public class AdminServices {
    
    AdminRepository repo = new AdminRepository();
    
    public List<Student> fetchStudents(){
        return repo.fetchStudentData();
    }
}
