package com.yo.day1.dto.parent;

import com.yo.day1.domain.entity.enums.Gender;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ParentResponse {

    private Long id;

    private String fullName;

    private String phoneNumber;

    private String email;

    private String address;

    private Gender gender = Gender.MALE;

    private String relationship;

    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
