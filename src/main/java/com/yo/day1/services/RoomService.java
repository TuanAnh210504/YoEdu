package com.yo.day1.services;


import com.yo.day1.dto.room.RoomResponse;
import com.yo.day1.dto.room.RoomUpsertRequest;

import java.util.List;
import java.util.Optional;

public interface RoomService {
    List<RoomResponse> findAll();
    Optional<RoomResponse> findById(Long id);
    RoomResponse save(RoomUpsertRequest request);
    RoomResponse update(RoomUpsertRequest request, Long id);
    void deleteById(Long id);
}
