package com.yo.day1.services.impl;

import com.yo.day1.domain.entity.Course;
import com.yo.day1.dto.course.CourseResponse;
import com.yo.day1.dto.course.CourseUpsertRequest;
import com.yo.day1.repository.CourseRepository;
import com.yo.day1.services.CourseService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {
    private final CourseRepository courseRepository;
    private final ModelMapper modelMapper;

    public CourseResponse map(Course course) {
        return modelMapper.map(course, CourseResponse.class);
    }

    public List<CourseResponse> findAll() {
        return courseRepository.findAll().stream().map(s -> map(s)).toList();
    }

    public Optional<CourseResponse> findCourseById(Long id) {
        return courseRepository.findById(id).map(this::map);
    }

    public CourseResponse saveCourse(CourseUpsertRequest request) {
        Course course = modelMapper.map(request, Course.class);
        Course result = courseRepository.save(course);
        return map(result);
    }

    public CourseResponse updateCourse(CourseUpsertRequest request, Long id) {
        Course course = modelMapper.map(request, Course.class);
        course.setId(id);
        Course result = courseRepository.save(course);
        return map(result);
    }

    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }
    public List<Course> findByCourseActive(String name) {
        return courseRepository.findByCourseActive();
    }


}
