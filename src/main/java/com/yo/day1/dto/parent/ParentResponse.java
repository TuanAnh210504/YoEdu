package com.yo.day1.dto.parent;

import com.yo.day1.domain.entity.enums.Gender;
import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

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
}
