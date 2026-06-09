package com.srimani.Mini_StudentManagementAPI;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
public class Student { //Student is the table name

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private int id;


    @NotBlank(message = "Name should not be blank")
    @Size(min=3,max=10)
    private String name;
    private String course;

    @Email
    private String email;
    @Max(value=100, message="marks cannot be greater than 100")
    private int marks;
    //@PositiveOrZero
    //@Positive

    public Student(){};

    public Student(int id, String name, String course, int marks) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }
}
