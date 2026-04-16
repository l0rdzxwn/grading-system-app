package com.evaluenet.models;

public class Section {
    private int id;
    private String name;
    private String code;
    
    public Section(String name, String code){
        this.name = name;
        this.code = code;
    }
    
    public int getID(){ return id; }
    public String getName(){ return name; }
    public String getCode(){ return code; }
}
