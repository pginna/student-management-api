package com.code.interview.studentmanagementapi.service;

import com.code.interview.studentmanagementapi.entity.Course;
import com.code.interview.studentmanagementapi.entity.Student;
import com.code.interview.studentmanagementapi.entity.StudentCourse;
import com.code.interview.studentmanagementapi.exception.ResourceNotFoundException;
import com.code.interview.studentmanagementapi.repository.CourseRepository;
import com.code.interview.studentmanagementapi.repository.StudentCourseRepository;
import com.code.interview.studentmanagementapi.repository.StudentRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@Transactional
@AllArgsConstructor
@NoArgsConstructor
public class StudentServiceImpl implements StudentService{

    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private StudentCourseRepository studentCourseRepository;

    @Transactional(readOnly = true)
    public List<Student> finalAllStudents(){
        return studentRepository.findAll();
    }

    public void saveStudent(Student student){
        studentRepository.save(student);
    }

    public Student assignCourseToStudent(Integer studentId, Integer courseId){
        Student student = studentRepository.findById(studentId).orElseThrow(() -> new ResourceNotFoundException("student not found" + studentId));
        Course course = courseRepository.findById(courseId).orElseThrow(() -> new ResourceNotFoundException("course not found" + courseId));
        StudentCourse studentCourse = new StudentCourse();
        studentCourse.setStudentId(student.getId());
        studentCourse.setCourseId(course.getId());
        studentCourseRepository.save(studentCourse);
        return student;
    }

    @Override
    public Student findStudentById(Integer studentId) {
        return studentRepository.findById(studentId).orElseThrow(() -> new ResourceNotFoundException("student not found" + studentId));
    }

    @Override
    public List<Student> findStudentByCourseId(Integer courseId) {
        return studentRepository.findByCourseId(courseId);
    }

    @Override
    public Student updateStudent(Integer studentId, Student student) {
        Student studentToUpdate = studentRepository.findById(studentId).orElseThrow(() -> new ResourceNotFoundException("student not found" + studentId));
        studentToUpdate.setName(student.getName());
       return  studentRepository.save(studentToUpdate);
    }

    @Override
    public void deleteStudent(Integer studentId) {
        Student studentToDelete = studentRepository.findById(studentId).orElseThrow(() -> new ResourceNotFoundException("student not found" + studentId));
        studentRepository.delete(studentToDelete);
    }
}
