package com.yo.day1.domain.entity;

import com.yo.day1.domain.AuditableEntity;
import com.yo.day1.domain.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Null;
import lombok.Data;
import org.springframework.data.domain.Auditable;

@Entity
@Data
public class Course extends AuditableEntity{
    @Column(columnDefinition = "varchar(20)")
    private String courseCode;

    @Column(columnDefinition = "varchar(100)")
    private String courseName;

    @Column(columnDefinition = "text")
    private String description;

    @Column(nullable = false,columnDefinition = "double")
    private double tuiTionFee;

    @Column(nullable = false,columnDefinition = "int")
    private int totalSessions;

    private byte isActive;
}
