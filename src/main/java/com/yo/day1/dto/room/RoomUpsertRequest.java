package com.yo.day1.dto.room;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoomUpsertRequest {

    @NotBlank
    @Size(min = 2, max = 20)
    private String roomCode;

    @NotBlank
    @Size(max = 100)
    private String name;

    @Min(1)
    @Max(50)
    private int capacity;

    @Size(max = 100)
    private String description;
}
