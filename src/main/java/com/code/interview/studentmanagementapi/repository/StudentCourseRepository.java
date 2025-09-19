package com.code.interview.studentmanagementapi.repository;

import com.code.interview.studentmanagementapi.entity.Course;
import com.code.interview.studentmanagementapi.entity.StudentCourse;
import com.code.interview.studentmanagementapi.entity.StudentCourseId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentCourseRepository  extends JpaRepository<StudentCourse, StudentCourseId> {
}
