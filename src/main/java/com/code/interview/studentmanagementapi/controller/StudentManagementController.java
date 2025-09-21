package com.code.interview.studentmanagementapi.controller;

import com.code.interview.studentmanagementapi.entity.Course;
import com.code.interview.studentmanagementapi.entity.Student;
import com.code.interview.studentmanagementapi.repository.CourseRepository;
import com.code.interview.studentmanagementapi.repository.StudentRepository;
import com.code.interview.studentmanagementapi.service.CourseService;
import com.code.interview.studentmanagementapi.service.StudentService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin
@RequestMapping("api/v1/")
@Validated
public class StudentManagementController {
    @Autowired
    private StudentService studentService;

    @Autowired
    private CourseService courseService;


    // get all students
    @GetMapping("/students")
    public List<Student> getAllStudents(){
        return studentService.finalAllStudents();
    }

    // create student rest api
    @PostMapping("/students")
    public void createStudent(@Valid @RequestBody Student student) {
         studentService.saveStudent(student);
    }

    // get  student by Id
    @GetMapping("/students/{studentId}")
    public ResponseEntity<Student> getStudentById(@PathVariable @Min(1) int studentId){
        Student student =  studentService.findStudentById(studentId);
        return ResponseEntity.ok(student);
    }

    // update student rest api

    @PutMapping("/students/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Integer id, @RequestBody Student s){
        Student student =studentService.updateStudent(id,s);
        return ResponseEntity.ok(student);
    }

    // delete student rest api
    @DeleteMapping("/students/{id}")
    public ResponseEntity<Map<String, Boolean>> deleteStudent(@PathVariable Integer id){
        studentService.deleteStudent(id);
        Map<String, Boolean> response = new HashMap<>();
        response.put("deleted", Boolean.TRUE);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/courses/{studentId}")
    public List<Course> getCoursesStudentById(@PathVariable int studentId){
       return  courseService.finalCoursesByStudentId(studentId);

    }


    // get  courses student by Id
    @GetMapping("/students-by-course/{courseId}")
    public List<Student> getStudentsByCourseId(@PathVariable int courseId){
        return studentService.findStudentByCourseId(courseId);
    }


    // get all courses
    @GetMapping("/courses")
    public List<Course> getAllCourses(){
        return courseService.finalAllCourses();
    }

    // create Course rest api
    @PostMapping("/courses")
    public void createCourse(@RequestBody Course course) {
         courseService.saveCourse(course);
    }

    @PutMapping("/{studentId}/course/{courseId}")
    public Student assignCourse(@PathVariable int studentId, @PathVariable int courseId){
        return studentService.assignCourseToStudent(studentId, courseId);
    }

}
