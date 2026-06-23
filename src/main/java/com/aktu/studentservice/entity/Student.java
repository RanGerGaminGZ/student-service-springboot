package com.aktu.studentservice.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Student {
    @Id
    private int id;
    private String name;
    private String branch;
    private int semester;

    public Student() {
    }

    public Student(int id, String name, String branch, int semester) {
        this.id = id;
        this.name = name;
        this.branch = branch;
        this.semester = semester;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getBranch() { return branch; }
    public void setBranch(String branch) { this.branch = branch; }
    public int getSemester() { return semester; }
    public void setSemester(int semester) { this.semester = semester; }
}