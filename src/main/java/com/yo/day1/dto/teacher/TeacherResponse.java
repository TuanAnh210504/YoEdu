package com.yo.day1.dto.teacher;

import com.yo.day1.domain.enums.TeacherRole;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TeacherResponse {

    private Long id;

    private String teacherCode;

    private String fullName;

    private String email;

    private String phone;

    private TeacherRole teacherRole = TeacherRole.TEACHER;

    private String cccdImageUrl;

    private boolean isActive = true;

    private LocalDateTime createDate;
    private LocalDateTime updateDate;
}
