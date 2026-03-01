/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.evaluenet.models;

/**
 *
 * @author lordz
 */
public class Student {
    private String lrn;
    private String name;
    private String sex;
    private String birthday;
    private String age;
    private String motherTongue;
    private String ethnicGroup;
    private String religion;
    private String address;
    private String fatherName;
    private String motherName;
    private String contactNumber;
    private String learningModality;
    private String strand;
    private String sectionAssigned;

    // --- Constructor ---
    public Student(String lrn, String name, String sex, String birthday, String age, 
                   String motherTongue, String ethnicGroup, String religion, String address, 
                   String fatherName, String motherName, String contactNumber, 
                   String learningModality, String strand, String sectionAssigned) {
        this.lrn = lrn;
        this.name = name;
        this.sex = sex;
        this.birthday = birthday;
        this.age = age;
        this.motherTongue = motherTongue;
        this.ethnicGroup = ethnicGroup;
        this.religion = religion;
        this.address = address;
        this.fatherName = fatherName;
        this.motherName = motherName;
        this.contactNumber = contactNumber;
        this.learningModality = learningModality;
        this.strand = strand;
        this.sectionAssigned = sectionAssigned;
    }

    // --- Getters and Setters ---

    public String getLrn() { return lrn; }
    public void setLrn(String lrn) { this.lrn = lrn; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSex() { return sex; }
    public void setSex(String sex) { this.sex = sex; }

    public String getBirthday() { return birthday; }
    public void setBirthday(String birthday) { this.birthday = birthday; }

    public String getAge() { return age; }
    public void setAge(String age) { this.age = age; }

    public String getMotherTongue() { return motherTongue; }
    public void setMotherTongue(String motherTongue) { this.motherTongue = motherTongue; }

    public String getEthnicGroup() { return ethnicGroup; }
    public void setEthnicGroup(String ethnicGroup) { this.ethnicGroup = ethnicGroup; }

    public String getReligion() { return religion; }
    public void setReligion(String religion) { this.religion = religion; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getFatherName() { return fatherName; }
    public void setFatherName(String fatherName) { this.fatherName = fatherName; }

    public String getMotherName() { return motherName; }
    public void setMotherName(String motherName) { this.motherName = motherName; }

    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }

    public String getLearningModality() { return learningModality; }
    public void setLearningModality(String learningModality) { this.learningModality = learningModality; }

    public String getStrand() { return strand; }
    public void setStrand(String strand) { this.strand = strand; }

    public String getSectionAssigned() { return sectionAssigned; }
    public void setSectionAssigned(String sectionAssigned) { this.sectionAssigned = sectionAssigned; }

}
