package com.yo.day1.dto.courseClass;

import com.yo.day1.domain.entity.ScheduleSlot;
import com.yo.day1.domain.entity.Teacher;
import com.yo.day1.domain.entity.enums.ClassStatus;
import com.yo.day1.dto.course.CourseResponse;
import com.yo.day1.dto.room.RoomResponse;
import com.yo.day1.dto.teacher.TeacherResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CourseClassResponse{
        private Long id;

        private String classCode;

        private String name;

        private CourseResponse course;

        private RoomResponse room;

        private ScheduleSlot slot;

        private TeacherResponse mainTeacher;

        private TeacherResponse assistantTeacher;

        private LocalDate startDate;
        private LocalDate endDate;

        private int maxStudents;

        private double tuitionFee;

        private ClassStatus status;
}

