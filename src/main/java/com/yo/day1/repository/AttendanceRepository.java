package com.yo.day1.repository;

import com.yo.day1.domain.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.sql.Date;
import java.time.LocalDate;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    Boolean existsByCourseClassIdAndStudentIdAndAttendanceDate(Long courseClassId,
                                                              Long studentId, LocalDate attendanceDate);
    java.util.List<Attendance> findByCourseClassId(Long courseClassId);
    java.util.List<Attendance> findByStudentId(Long studentId);
}
