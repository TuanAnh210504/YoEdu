package com.yo.day1.dto.teacher;

import com.yo.day1.domain.entity.enums.TeacherRole;
import jakarta.validation.constraints.Size;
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

    private String name;

    private String email;

    private String phone;

    private TeacherRole teacherRole = TeacherRole.TEACHER;

    private String cccdImageUrl;

    private boolean isActive = true;

    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
