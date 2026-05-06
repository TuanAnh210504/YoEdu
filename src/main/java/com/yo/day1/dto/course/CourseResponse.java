package com.yo.day1.dto.course;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourseResponse {

    private long id;

    private String courseCode;

    private String courseName;

    private String description;

    private double tuiTionFee;

    private int totalSessions;

    private byte isActive;

    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
