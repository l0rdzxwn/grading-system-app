/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.evaluenet.models;

/**
 *
 * @author lordz
 */
public class Schedule {
    private int sectionID;
    private int subjectID;
    private String adviserName;
    
    public Schedule(int sectionID, int subjectID, String adviserName){
        this.sectionID = sectionID;
        this.subjectID = subjectID;
        this.adviserName = adviserName;
    }
    
    public int getSectionID(){ return sectionID; }
    public int getSubjectID(){ return subjectID; }
    public String getName(){ return adviserName; }
}
