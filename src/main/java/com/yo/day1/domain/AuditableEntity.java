package com.yo.day1.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@MappedSuperclass
@Getter
@Setter
public class AuditableEntity extends BaseEntity{
    @CreationTimestamp
    @Column(name = "created_at",nullable = false, updatable = false)
    private LocalDateTime createDate;

    @UpdateTimestamp
    @Column(name = "updated_at",nullable = false)
    private LocalDateTime updateDate;

    @PrePersist
    private void save(){
        createDate = LocalDateTime.now();
        updateDate = LocalDateTime.now();
    }
    @PreUpdate
    private void update(){
        updateDate = LocalDateTime.now();
    }
}
