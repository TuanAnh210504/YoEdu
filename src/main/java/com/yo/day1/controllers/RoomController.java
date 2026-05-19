package com.yo.day1.controllers;

import com.yo.day1.common.ApiResponse;
import com.yo.day1.dto.room.RoomResponse;
import com.yo.day1.dto.room.RoomUpsertRequest;
import com.yo.day1.services.RoomService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/api/rooms")
public class RoomController {
    private final RoomService roomService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<ApiResponse<List<RoomResponse>>> getRooms() {
        return ResponseEntity.ok(ApiResponse.success(roomService.findAll()));
    }
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<RoomResponse>> getRoomById(@PathVariable Long id) {
        Optional<RoomResponse> roomOptional = roomService.findById(id);
        if (roomOptional.isPresent()) {
            return ResponseEntity.ok(ApiResponse.success(roomOptional.get()));
        }else
            return ResponseEntity.notFound().build();
    }
    @PostMapping
    public ResponseEntity<ApiResponse<RoomResponse>> create(@RequestBody @Valid RoomUpsertRequest room) {
        return ResponseEntity.ok(ApiResponse.success(roomService.save(room)));
    }
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<RoomResponse>> update(@PathVariable Long id,
                                                            @RequestBody @Valid RoomUpsertRequest room) {
        return ResponseEntity.ok(ApiResponse.success(roomService.update(room,id)));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        roomService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
