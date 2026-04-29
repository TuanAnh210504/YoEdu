package com.yo.day1.controllers;

import com.yo.day1.common.exception.NotFoundException;
import com.yo.day1.dto.student.StudentResponse;
import com.yo.day1.dto.student.StudentUpsertRequest;
import com.yo.day1.services.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor // thây cho constructor
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService studentService;

    @GetMapping
    public ResponseEntity<List<StudentResponse>> findAll(){
        return ResponseEntity.ok(studentService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponse> findById(@PathVariable long id){
        return studentService.findById(id)
                .map(stu->ResponseEntity.ok(stu))
                .orElseGet(()->ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<StudentResponse> create(@Valid @RequestBody StudentUpsertRequest student){ //@valid để validation chạy
        return ResponseEntity.ok(studentService.create(student));
    }
    @PutMapping("/{id}")
    public ResponseEntity<StudentResponse> update(@PathVariable long id, StudentUpsertRequest student){
        return ResponseEntity.ok(studentService.update(id,student));
    }
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<StudentResponse> delete(@PathVariable long id) throws NotFoundException {
        studentService.delete(id);
        return ResponseEntity.ok().build();
    }
}
