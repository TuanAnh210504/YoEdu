package com.yo.day1.dto.teacher;

import com.yo.day1.domain.entity.enums.TeacherRole;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TeacherUpsertRequest {
    @NotBlank(message = "mã giáo viên không được để trống")
    @Size(max = 20)
    private String teacherCode;

    @NotBlank(message = "Tên giáo viên không được trống")
    @Size(max = 50)
    private String name;

    @Email
    @Size(max = 100)
    @NotBlank
    private String email;

    @NotBlank(message = "Số điện thoại không được trống")
    @Pattern(regexp = "^(84|0[35789])+([0-9]{8})$")
    private String phone;

    @NotNull
    private TeacherRole teacherRole = TeacherRole.TEACHER;

    @NotBlank
    @Size(max = 600)
    private String cccdImageUrl;

    @NotNull
    private boolean isActive = true;
}
