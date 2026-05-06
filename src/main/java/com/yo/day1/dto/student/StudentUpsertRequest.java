package com.yo.day1.dto.student;

import com.yo.day1.domain.entity.enums.Gender;
import com.yo.day1.domain.entity.enums.StudentStatus;
import jakarta.persistence.Column;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

//người dùng gửi phản hồi
@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentUpsertRequest {

    @Size(min = 2, max = 20)
    private String studentCode;

    @NotBlank
    @Size(max = 50)
    private String fullName;

    @Past // kểm tra 1 ngày trong quas khws
    private LocalDate dateOfBirth;

    @NotNull
    private Gender gender = Gender.MALE;

    @NotBlank
    @Size(min = 1, max = 2)
    private String gradeLevel;

    @Size(max = 236)
    private String schoolName;

    @Pattern(regexp = "^(84|0[35789])+([0-9]{8})$")
    private String phone;

    @NotNull
    private StudentStatus status = StudentStatus.ACTIVE;

    @Min(value = 0)
    @Max(value = 10)
    private BigDecimal latestScore = BigDecimal.ZERO;

    @Size(max = 255)
    private String note;

    @Positive // phải la số dương
    private Long parentId;

}
