package com.code.interview.studentmanagementapi.service;

import com.code.interview.studentmanagementapi.entity.Student;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface StudentService {
    public List<Student> finalAllStudents();
    public void saveStudent(Student student);
    public Student assignCourseToStudent(Integer studentId, Integer courseId);
    public Student findStudentById(Integer studentId);
    public List<Student> findStudentByCourseId(Integer courseId);
    Student updateStudent(Integer id, Student student);
    public void deleteStudent(Integer id);




}
