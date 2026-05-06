package com.yo.day1.dto.course;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CourseUpsertRequest {

    @NotBlank
    @Size(max = 20)
    private String courseCode;

    @Size(max = 100)
    @NotBlank
    private String courseName;

    @Size(max = 500)
    @NotBlank
    private String description;

    @NotBlank
    private double tuiTionFee;

    @NotNull
    private int totalSessions;

    @NotNull
    private byte isActive;
}
