package com.code.interview.studentmanagementapi.service;

import com.code.interview.studentmanagementapi.entity.Course;
import com.code.interview.studentmanagementapi.repository.CourseRepository;
import com.code.interview.studentmanagementapi.repository.StudentRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@AllArgsConstructor
@NoArgsConstructor
public class CourseServiceImpl implements CourseService{

    @Autowired
    private CourseRepository courseRepository;
    @Override
    public List<Course> finalAllCourses() {
        return courseRepository.findAll();
    }

    @Override
    public void saveCourse(Course course) {
        courseRepository.save(course);

    }

    @Override
    public List<Course> finalCoursesByStudentId(Integer studentId) {
        return courseRepository.findCoursesByStudentId(studentId);
    }
}
