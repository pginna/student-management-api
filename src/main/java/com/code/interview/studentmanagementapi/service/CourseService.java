package com.code.interview.studentmanagementapi.service;

import com.code.interview.studentmanagementapi.entity.Course;
import com.code.interview.studentmanagementapi.entity.Student;

import java.util.List;

public interface CourseService {

    public List<Course> finalAllCourses();
    public void saveCourse(Course course);
    public List<Course> finalCoursesByStudentId(Integer studentId);
}
