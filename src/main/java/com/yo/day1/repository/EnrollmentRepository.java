package com.yo.day1.repository;

import com.yo.day1.domain.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    boolean existsByStudentIdAndCourseClassId(Long studnentId, Long courseClassId);
    long countByCourseClassIdAndStatus(Long courseClassId, com.yo.day1.domain.enums.EnrollmentStatus status);

    java.util.List<Enrollment> findByCourseClassId(Long courseClassId);

    java.util.Optional<Enrollment> findByStudentIdAndCourseClassId(Long studentId, Long courseClassId);

    java.util.List<Enrollment> findByStudentId(Long studentId);
}
