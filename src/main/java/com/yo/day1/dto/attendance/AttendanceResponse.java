package com.yo.day1.dto.attendance;

import com.yo.day1.domain.entity.Student;
import com.yo.day1.domain.entity.User;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class AttendanceResponse{ //defaut cùng packege là public khác là

    private Long id;

    private Long courseClassId;

    private String className;

    private Long studentId;

    private String studentName;

    private Student student;

    private LocalDate attendanceDate;

    private String status;

    private String note;

    private Long RecordedByUserId;

    private String RecordedByUsername;

    LocalDateTime createAt;
    LocalDateTime updateAt;
}
