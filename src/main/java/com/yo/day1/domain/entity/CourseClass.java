package com.yo.day1.domain.entity;

import com.yo.day1.domain.AuditableEntity;
import com.yo.day1.domain.entity.enums.ClassStatus;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "course_class")
public class CourseClass extends AuditableEntity {
    @Column(length = 20)
    private String classCode;

    @Column(length = 100)
    private String name;

    @ManyToOne
    @JoinColumn(name = "course_id",nullable = false)
    private Course course;

    @ManyToOne
    @JoinColumn(name = "room_id",nullable = false)
    private Room room;


    @ManyToOne
    @JoinColumn(name = "scheduleSlot_slot_id",nullable = false)
    private ScheduleSlot slot;

    @ManyToOne
    @JoinColumn(name = "mainTecher_id",nullable = false)
    private Teacher mainTeacher;

    @ManyToOne
    @JoinColumn(name = "assistantTecher_id" )
    private Teacher assistantTeacher;

    private LocalDate startDate;
    private LocalDate endDate;

    private int maxStudents;
    private double tuitionFee;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 20)
    private ClassStatus status = ClassStatus.OPEN;
}
