package com.example.testspringboot.models;

import jakarta.persistence.*;
import lombok.Getter;

@Entity
@Table(name = "registration")
public class Registration {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Getter
    private int studentId;
    @Getter
    private int courseId;
    @Getter
    private String semester;

    public Registration() {}

    public Registration(Student student, Course course, String semester) {
        this.studentId = student.getId();
        this.courseId = course.getId();
        this.semester = semester;
    }

}