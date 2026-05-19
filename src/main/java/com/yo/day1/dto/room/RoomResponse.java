package com.yo.day1.dto.room;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoomResponse {
    private long id;

    private String roomCode;

    private String name;

    private int capacity;

    private String description;

    private LocalDateTime createDate;

    private LocalDateTime updateDate;
}
