package com.code.interview.studentmanagementapi.repository;

import com.code.interview.studentmanagementapi.entity.Course;
import com.code.interview.studentmanagementapi.entity.Student;
import com.code.interview.studentmanagementapi.entity.StudentCourse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class StudentRepositoryTest {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private TestEntityManager testEntityManager;



    @BeforeEach
    void setUp() {
        Student student = new Student();
       // student.setId(1);
        student.setName("John");
        studentRepository.save(student);


        Course course = new Course();
       // course.setId(1);
        course.setCourse("MATH");
        testEntityManager.persistAndFlush(course);

        StudentCourse studentCourse = new StudentCourse();
        studentCourse.setStudentId(1);
        studentCourse.setCourseId(1);
        testEntityManager.persistAndFlush(studentCourse);


    }

    @Test
    void testSaveStudent() {


        // When
        List<Student> s = studentRepository.findAll();
        assertThat(s).hasSize(1);
    }
    @Test
    void testFindById() {
        List<Student> s = studentRepository.findByCourseId(1);
        assertThat(s).hasSize(0);
    }


}
