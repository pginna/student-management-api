package com.code.interview.studentmanagementapi.repository;

import com.code.interview.studentmanagementapi.entity.Course;
import com.code.interview.studentmanagementapi.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course,Integer> {

    @Query(value = "SELECT c FROM Student s JOIN StudentCourse sc ON s.id = sc.studentId JOIN Course c ON sc.courseId = c.id WHERE s.id = :studentId")
    List<Course> findCoursesByStudentId(@Param("studentId") Integer studentId);
}
