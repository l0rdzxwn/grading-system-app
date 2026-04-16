/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.evaluenet.services;

import com.evaluenet.models.Schedule;
import com.evaluenet.models.Student;
import com.evaluenet.models.Subject;
import com.evaluenet.models.Section;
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
    
    public void insertSubject(String name, String section, String strand, String teacher){
        Subject subject = new Subject(name, section, strand, teacher);
        repo.insertSubject(subject);
    }
    
    public List<String> fetchSubjects(){
        return repo.fetchSubjects();
    }

    public List<Section> fetchSections(String strand){
        return repo.fetchSections(strand);
    }
    
    public void insertSchedule(String Subject, String Section, String adviser){
        List<Integer> idList = repo.getID(Subject, Section);
        Schedule schedule = new Schedule(idList.get(1),idList.get(0),adviser);
        repo.createSchedule(schedule);
    }
}
