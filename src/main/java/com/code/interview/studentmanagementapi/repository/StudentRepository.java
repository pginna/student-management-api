package com.code.interview.studentmanagementapi.repository;

import com.code.interview.studentmanagementapi.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student,Integer> {


    @Query(value = "SELECT s FROM Student s JOIN StudentCourse sc ON s.id = sc.studentId JOIN Course c ON sc.courseId = c.id WHERE c.id = :courseId")
    List<Student> findByCourseId(@Param("courseId") Integer courseId);

    @Query(value = "SELECT s FROM Student s JOIN StudentCourse sc ON s.id = sc.studentId JOIN Course c ON sc.courseId = c.id WHERE c.course = :courseTitle")
    List<Student> findStudentsByCourseTitle(@Param("courseTitle") String courseTitle);


}

