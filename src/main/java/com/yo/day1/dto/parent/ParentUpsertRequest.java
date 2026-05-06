package com.yo.day1.dto.parent;

import com.yo.day1.domain.entity.enums.Gender;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ParentUpsertRequest {

    @NotBlank
    @Size(max = 50)
    private String fullName;

    @Pattern(regexp = "^(84|0[35789])+([0-9]{8})$")
    private String phoneNumber;

    @NotBlank
    @Email
    private String email;

    @NotBlank
    @Size(max = 500)
    private String address;

    @NotNull
    private Gender gender = Gender.MALE;

    @NotBlank
    @Size(max = 50)
    private String relationship;

}
