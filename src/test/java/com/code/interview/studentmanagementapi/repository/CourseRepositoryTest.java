package com.code.interview.studentmanagementapi.repository;

import com.code.interview.studentmanagementapi.entity.Course;
import com.code.interview.studentmanagementapi.entity.Student;
import com.code.interview.studentmanagementapi.entity.StudentCourse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;


@DataJpaTest
class CourseRepositoryTest {
    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private TestEntityManager testEntityManager;

    @BeforeEach
    void setUp() {


        Course course = new Course();
        // course.setId(1);
        course.setCourse("MATH");
        courseRepository.save(course);
    }

    @Test
    void testSaveCourse() {
        // When
        List<Course> s = courseRepository.findAll();
        assertThat(s).hasSize(1);
    }

}
