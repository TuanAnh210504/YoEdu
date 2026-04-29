package com.yo.day1.controllers;

import com.yo.day1.common.ApiResponse;
import com.yo.day1.domain.entity.Teacher;
import com.yo.day1.services.TeacherService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/api/teachers")
@RequiredArgsConstructor
public class TeacherController {
    private final TeacherService teacherService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Teacher>>> getAllTeachers(){
        return ResponseEntity.ok(ApiResponse.success(teacherService.findAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Teacher>> getTeacherById(@PathVariable("id") Long id){
        Optional<Teacher> teacher = teacherService.findById(id);
        if(teacher.isPresent()){
            return ResponseEntity.ok(ApiResponse.success(teacher.get()));
        }else
            return ResponseEntity.notFound().build();
    }
    @PostMapping
    public ResponseEntity<ApiResponse<Teacher>> addTeacher(@RequestBody Teacher teacher){
        return ResponseEntity.ok(ApiResponse.success(teacherService.save(teacher)));
    }
    @PutMapping("/{id}")
    public  ResponseEntity<ApiResponse<Teacher>> updateTeacher(@PathVariable("id") Long id, @RequestBody Teacher teacher){
        teacher.setId(id);
        return ResponseEntity.ok(ApiResponse.success(teacherService.save(teacher)));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Teacher>> deleteTeacher(@PathVariable("id") Long id){
        teacherService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
