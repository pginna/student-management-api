package com.code.interview.studentmanagementapi.service;

import com.code.interview.studentmanagementapi.entity.Student;
import com.code.interview.studentmanagementapi.repository.CourseRepository;
import com.code.interview.studentmanagementapi.repository.StudentCourseRepository;
import com.code.interview.studentmanagementapi.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StudentServiceImplTest {
    @Mock
    private StudentRepository studentRepository;
    @Mock
    private CourseRepository courseRepository;

    @Mock
    private StudentCourseRepository studentCourseRepository;

    @InjectMocks
    private StudentServiceImpl studentService;

    @Test
    void finalAllStudents() {
    }

    @Test
    void saveStudent() {
    }

    @Test
    void assignCourseToStudent() {
    }

    @Test
    void findStudentById() {
        // Given
        Student student = new Student(1, "Jane","test@email.com","111-2222-3333");
        when(studentRepository.findById(1)).thenReturn(Optional.of(student));
        Student found = studentService.findStudentById(1);
        assertThat(found.getName()).isEqualTo("Jane");

    }

    @Test
    void findStudentByCourseId() {
    }

    @Test
    void updateStudent() {
    }

    @Test
    void deleteStudent() {
    }
}
