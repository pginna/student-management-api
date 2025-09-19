package com.code.interview.studentmanagementapi.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;


@Entity
@Table(name = "student")
@Data
@AllArgsConstructor
@NoArgsConstructor
//@JsonIgnoreProperties("courses")
public class Student {

    // Columns

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "name")
    private String name ;

    // Relations
//
//  @ManyToMany
//    @JoinTable(name = "student_course",
//            joinColumns = @JoinColumn(name = "student_id"),
//            inverseJoinColumns = @JoinColumn(name = "course_id")
//    )
//
//    private Set<Course> courses = new HashSet<>();
//
//    // Helper Functions
//
//    public void assignCourse(Course course){
//        courses.add(course);
//    }

}
