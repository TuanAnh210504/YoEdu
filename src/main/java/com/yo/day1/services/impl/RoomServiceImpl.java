package com.yo.day1.services.impl;

import com.yo.day1.domain.entity.Room;
import com.yo.day1.dto.room.RoomResponse;
import com.yo.day1.dto.room.RoomUpsertRequest;
import com.yo.day1.repository.RoomRepository;
import com.yo.day1.services.RoomService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService {
    private final RoomRepository roomRepository;
    private final ModelMapper modelMapper;

    private RoomResponse map(Room room) {
        return modelMapper.map(room, RoomResponse.class);
    }
    public List<RoomResponse> findAll(){
        return roomRepository.findAll().stream().map(s->map(s)).toList();
    }
    public Optional<RoomResponse> findById(Long id){
        return roomRepository.findById(id).map(this::map); //giống map(s->map(s))
    }

    public RoomResponse save(RoomUpsertRequest request) {
        Room room = modelMapper.map(request, Room.class); //khởi tạo
        Room result = roomRepository.save(room); // lưu  đối tượng vừa khởi
        return map(result); // trả về đối tượng vừa lưu
    }
    public RoomResponse update(RoomUpsertRequest request, Long id) {
        Room room = modelMapper.map(request, Room.class); //khởi tạo
        room.setId(id);
        Room result = roomRepository.save(room); // lưu  đối tượng vừa khởi
        return map(result); // trả về đối tượng vừa lưu
    }
    public void deleteById(Long id) {
        roomRepository.deleteById(id);
    }

}
