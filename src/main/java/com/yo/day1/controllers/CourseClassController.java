package com.yo.day1.controllers;

import com.yo.day1.common.ApiResponse;
import com.yo.day1.common.exception.NotFoundException;
import com.yo.day1.dto.courseClass.CourseClassResponse;
import com.yo.day1.dto.courseClass.CourseClassUpsertRequest;
import com.yo.day1.services.CourseClassService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/api/course-classes")
public class CourseClassController {
    private final CourseClassService courseClassService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<CourseClassResponse>>> getAllCourseClass() {
        return ResponseEntity.ok(ApiResponse.success(courseClassService.findAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CourseClassResponse>> getCourseClassById(@Valid @PathVariable("id")
                                                                                   Long id) {
        Optional<CourseClassResponse> courseClass = courseClassService.findById(id);
        if (courseClass.isPresent()) {
            return ResponseEntity.ok(ApiResponse.success(courseClass.get()));
        }else
            return ResponseEntity.notFound().build();
     }
     @PostMapping
    public ResponseEntity<ApiResponse<CourseClassResponse>> createCourseClass(@Valid @RequestBody
                                                                                   CourseClassUpsertRequest courseClass){
        return ResponseEntity.ok(ApiResponse.success(courseClassService.create(courseClass)));
     }
     @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CourseClassResponse>> updateCourseClass(@Valid @PathVariable("id")
                      Long id,@RequestBody CourseClassUpsertRequest courseClass ) throws NotFoundException {
        return ResponseEntity.ok(ApiResponse.success(courseClassService.update(id,courseClass)));
     }
     @DeleteMapping("{id}")
     public ResponseEntity<ApiResponse<Void>> deleteCourseClass(@Valid @PathVariable("id") Long id){
        courseClassService.deleteById(id);
        return ResponseEntity.noContent().build();
     }
}
