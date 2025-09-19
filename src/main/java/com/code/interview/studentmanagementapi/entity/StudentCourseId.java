package com.code.interview.studentmanagementapi.entity;

import jakarta.persistence.Embeddable;
import lombok.Data;

import java.io.Serializable;

@Data
public class StudentCourseId implements Serializable {
    private static final long serialVersionUID = 1L;
    private Integer studentId ;
    private Integer courseId ;
}
