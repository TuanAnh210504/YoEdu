package com.yo.day1.dto.student;

import com.yo.day1.domain.entity.enums.Gender;
import com.yo.day1.domain.entity.enums.StudentStatus;
import jakarta.persistence.Column;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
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
    @Column(nullable = false,unique = true)
    private String studentCode;

    private String fullName;


    private LocalDate dateOfBirth;

    private Gender gender = Gender.MALE;


    private String gradeLevel;

    private String schoolName;

    @Pattern(regexp = "^(84|0[35789])+([0-9]{8})$")
    private String phone;

    private StudentStatus status = StudentStatus.ACTIVE;

    @Min(value = 0)
    @Max(value = 10)
    private BigDecimal latestScore = BigDecimal.ZERO;

    private String note;

    private Long parentId;

}
