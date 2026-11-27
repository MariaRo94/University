package org.example.university.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "student_teacher")
public class StudentTeacher {

    @Column(name = "student_id")
    private  Integer studentId;

    @Column(name = "teacher_id")
    private Integer teacherId;
}
