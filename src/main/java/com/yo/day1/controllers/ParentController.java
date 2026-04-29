package com.yo.day1.controllers;

import com.yo.day1.common.ApiResponse;
import com.yo.day1.domain.entity.Parent;
import com.yo.day1.services.ParentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/parents")
public class ParentController {
    private final ParentService parentService;
    @GetMapping
    public ResponseEntity<ApiResponse<List<Parent>>> getAllParents() {
        return ResponseEntity.ok(ApiResponse.success(parentService.findAll()));
    }
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Parent>> getParentById(@PathVariable Long id) {
        Optional<Parent> parentOptional = parentService.findById(id);
        if (parentOptional.isPresent()) {
            return ResponseEntity.ok(ApiResponse.success(parentOptional.get()));
        }else
            return ResponseEntity.notFound().build();
    }
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Parent>> updateParentById(@PathVariable Long id, @RequestBody Parent parent) {
        parent.setId(id);
        return ResponseEntity.ok(ApiResponse.success(parentService.save(parent)));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Parent>> deleteParentById(@PathVariable Long id) {
        parentService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
