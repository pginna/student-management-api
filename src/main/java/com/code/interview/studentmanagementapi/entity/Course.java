package com.code.interview.studentmanagementapi.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "course")
@Data
public class Course {

    // Columns

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "course")
    private String course ;

//    @ManyToMany(mappedBy = "courses")
//    private Set<Student> students = new HashSet<>();


}