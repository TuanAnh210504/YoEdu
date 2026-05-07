package com.yo.day1.controllers;

import com.yo.day1.common.ApiResponse;
import com.yo.day1.domain.entity.Parent;
import com.yo.day1.dto.parent.ParentResponse;
import com.yo.day1.dto.parent.ParentUpsertRequest;
import com.yo.day1.services.ParentService;
import jakarta.validation.Valid;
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
    public ResponseEntity<ApiResponse<List<ParentResponse>>> getAllParents() {
        return ResponseEntity.ok(ApiResponse.success(parentService.findAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ParentResponse>> getParentById(@Valid @PathVariable Long id) {
        Optional<ParentResponse> parentOptional = parentService.findById(id);
        if (parentOptional.isPresent()) {
            return ResponseEntity.ok(ApiResponse.success(parentOptional.get()));
        } else
            return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ParentResponse>> createParent(@Valid @RequestBody ParentUpsertRequest parent) {
        return ResponseEntity.ok(ApiResponse.success(parentService.create(parent)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ParentResponse>> updateParentById(@Valid @PathVariable Long id,
            @RequestBody ParentUpsertRequest parent) {
        return ResponseEntity.ok(ApiResponse.success(parentService.update(parent, id)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Parent>> deleteParentById(@Valid @PathVariable Long id) {
        parentService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
