package com.yo.day1.dto.courseClass;

import com.yo.day1.domain.entity.enums.ClassStatus;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CourseClassUpsertRequest {
    @NotBlank
    @Size(max = 20)
    private String classCode;

    @NotBlank
    @Size(max = 100)
    private String name;

    @NotNull
    private Long courseId;

    @NotNull
    private Long roomId;

    @NotNull
    private Long scheduleSlotId;

    @NotNull
    private Long mainTeacherId;

    private Long assistantTeacherId;

    @NotNull
    private LocalDate startDate;

    private LocalDate endDate;

    @NotNull
    @Min(1)
    private Integer maxStudents;

    @NotNull
    @DecimalMin("0.0")
    private Double tuitionFee;

    @NotNull
    private ClassStatus status;;
}
