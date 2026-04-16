/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.evaluenet.models;

/**
 *
 * @author lordz
 */
public class Subject {
    private int id;
    private String name;
    private String section;
    private String strand;
    private String teacher;
    
    public Subject(int id, String name, String section, String strand, String teacher){
        this.id = id;
        this.name = name;
        this.section = section;
        this.strand = strand;
        this.teacher = teacher;
    }
    
    public Subject(String name, String section, String strand, String teacher){
        this.name = name;
        this.section = section;
        this.strand = strand;
        this.teacher = teacher;
    }
    
    public Subject(int id, String name){
        this.id = id;
        this.name = name;
    }
    
    public int getID(){ return id; }
    public String getName(){ return name; }
    public String getSection(){ return section; }
    public String getStrand(){ return strand; }
    public String getTeacher(){ return teacher; }
    
}
