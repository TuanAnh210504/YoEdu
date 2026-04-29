package com.yo.day1.domain.entity;

import com.yo.day1.domain.AuditableEntity;
import com.yo.day1.domain.entity.enums.TeacherRole;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Data
@Table(name = "teachers")
public class Teacher extends AuditableEntity{
    @NotBlank(message = "mã giáo viên không được để trống")
    @Column(unique = true,nullable = false, length = 20,name = "teacher_code")
    private String teacherCode;

    @NotBlank(message = "Tên giáo viên không được trống")
    @Column(nullable = false, length = 50, name = "full_name")
    private String name;

    @Email
    @Column(unique = true, nullable = false,length = 100,name = "email")
    private String email;

    @NotBlank(message = "Số điện thoại không được trống")
    @Column(unique = true,nullable = false,length = 10,name = "phone_number")
    private String phone;

    @Enumerated(EnumType.STRING)
    @Column(name = "teacher_role", columnDefinition = "varchar(20) default 'TEACHER'")
    private TeacherRole teacherRole = TeacherRole.TEACHER;

    @Column(name = "cccd_image_url",columnDefinition = "TEXT")
    private String cccdImageUrl;

    @Column(columnDefinition = "boolean default true",name = "is_active")
    private boolean isActive = true;

}
