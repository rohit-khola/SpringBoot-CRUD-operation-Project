package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "students")
public class Student {

    @Id
    private String id;

    private String name;

    private String course;

    private String department;

    public Student(){};

    public Student(String id,String name,String course,String department)
    {
        this.id = id;
        this.name = name;
        this.course = course;
        this.department = department;
    }

    public String getID()
    {
        return id;
    }

    public void setID(String id)
    {
        this.id = id;
        return;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
        return;
    }

    public String getCourse()
    {
        return course;
    }

    public void setCourse(String course)
    {
        this.course = course;
        return;
    }

    public String getDepartment()
    {
        return department;
    }

    public void setDepartment(String department)
    {
        this.department = department;
        return;
    }
}
