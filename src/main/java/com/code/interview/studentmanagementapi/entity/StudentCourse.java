package com.code.interview.studentmanagementapi.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "student_course")
@Data
@IdClass(StudentCourseId.class)
public class StudentCourse {

    @Id
    @Column(name = "student_id")
    private int studentId;

    @Id
    @Column(name = "course_id")
    private int courseId;

}
