package com.yo.day1.services;

import com.yo.day1.common.exception.NotFoundException;
import com.yo.day1.domain.entity.CourseClass;
import com.yo.day1.dto.courseClass.CourseClassResponse;
import com.yo.day1.dto.courseClass.CourseClassUpsertRequest;

import java.util.List;
import java.util.Optional;

public interface CourseClassService {
    List<CourseClassResponse> findAll();
    Optional<CourseClassResponse> findById(Long id);
    CourseClassResponse create(CourseClassUpsertRequest request);
    CourseClassResponse update(Long id, CourseClassUpsertRequest request) throws NotFoundException;
    void deleteById(Long id);
    CourseClass getCourseClass(Long id) throws NotFoundException;
}
