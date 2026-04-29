package com.yo.day1.services;

import com.yo.day1.domain.entity.Course;

import java.util.List;
import java.util.Optional;

public interface CourseService {
    List<Course> findAll();
    Optional<Course> findCourseById(Long id);
    public Course saveCourse(Course course);
    Course updateCourse(Course course);
    void deleteCourse(Long id);
}
