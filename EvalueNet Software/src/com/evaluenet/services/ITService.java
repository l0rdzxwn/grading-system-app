/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.evaluenet.services;

import com.evaluenet.models.Account;
import com.evaluenet.models.Teacher;
import com.evaluenet.repository.AccountRepository;
import com.evaluenet.repository.TeacherRepository;
import java.util.List;
import java.util.Set;
import javax.swing.JOptionPane;
/**
 *
 * @author lordz
 */
public class ITService {
    
    private final AccountRepository accRepo = new AccountRepository();
    private final TeacherRepository tchRepo = new TeacherRepository();
    
    public Set<Account> getAll(){
        return accRepo.findAll();
    }
    
    public int getTeacherTotal(){
        return accRepo.countByType("Teacher");
    }
    
    public int getAdminTotal(){
        return accRepo.countByType("Admin");
    }
    
    public int getHRTotal(){
        return accRepo.countByType("HR");
    }
    
    public List<Teacher> getTeachers() {
        return tchRepo.fetchAllTeachers();
    }
    
    public void saveSQ(String username,String answer, String question){
        Set<Account> account = accRepo.findAll();
        for(Account acc: account){
            if(acc.getUsername().contains(username)){
                if(acc.getQuestion().equals("none")){
                    accRepo.saveSqDetails(question,answer,acc.getUsername());
                    JOptionPane.showMessageDialog(null,"Security Question for this account has been set successfully!");
                }
            }
        }
        
    }

    
}
