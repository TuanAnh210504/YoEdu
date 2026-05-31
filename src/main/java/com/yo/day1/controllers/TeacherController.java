package com.yo.day1.controllers;

import com.yo.day1.common.ApiResponse;
import com.yo.day1.domain.entity.Teacher;
import com.yo.day1.dto.teacher.TeacherResponse;
import com.yo.day1.dto.teacher.TeacherUpsertRequest;
import com.yo.day1.services.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import com.yo.day1.common.exception.NotFoundException;

@RestController
@RequestMapping(value = "/api/teachers")
@RequiredArgsConstructor
public class TeacherController {
    private final TeacherService teacherService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<TeacherResponse>>> getAllTeachers() {
        return ResponseEntity.ok(ApiResponse.success(teacherService.findAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<TeacherResponse>> getTeacherById(@Valid @PathVariable("id") Long id) {
        Optional<TeacherResponse> teacher = teacherService.findById(id);
        if (teacher.isPresent()) {
            return ResponseEntity.ok(ApiResponse.success(teacher.get()));
        } else
            return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<ApiResponse<TeacherResponse>> addTeacher(@Valid @RequestBody TeacherUpsertRequest teacher) {
        return ResponseEntity.ok(ApiResponse.success(teacherService.create(teacher)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<TeacherResponse>> updateTeacher(@Valid @PathVariable("id") Long id,
            @RequestBody TeacherUpsertRequest teacher) {
        return ResponseEntity.ok(ApiResponse.success(teacherService.update(teacher, id)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteTeacher(@PathVariable("id") Long id) throws NotFoundException {
        teacherService.deleteById(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
