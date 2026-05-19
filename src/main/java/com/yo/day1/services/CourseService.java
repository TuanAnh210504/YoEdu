package com.yo.day1.services;

import com.yo.day1.domain.entity.Course;
import com.yo.day1.dto.course.CourseResponse;
import com.yo.day1.dto.course.CourseUpsertRequest;

import java.util.List;
import java.util.Optional;

public interface CourseService {
    List<CourseResponse> findAll();
    Optional<CourseResponse> findCourseById(Long id);
    CourseResponse saveCourse(CourseUpsertRequest request);
    CourseResponse updateCourse(CourseUpsertRequest request, Long id);
    void deleteCourse(Long id);
    List<Course> findByCourseActive(String name);
}
