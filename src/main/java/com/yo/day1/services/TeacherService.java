package com.yo.day1.services;

import com.yo.day1.domain.entity.Teacher;
import com.yo.day1.dto.teacher.TeacherResponse;
import com.yo.day1.dto.teacher.TeacherUpsertRequest;

import java.util.List;
import java.util.Optional;

import com.yo.day1.common.exception.NotFoundException;

public interface TeacherService {
    List<TeacherResponse> findAll();
    Optional<TeacherResponse> findById(Long id);
    TeacherResponse create(TeacherUpsertRequest request);
    TeacherResponse update(TeacherUpsertRequest request, Long id);
    void deleteById(Long id) throws NotFoundException;
}
