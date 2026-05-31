package com.yo.day1.domain.entity;

import com.yo.day1.domain.AuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Setter
@Getter
@Table(name = "rooms")
public class Room extends AuditableEntity {

    @Column(nullable = false,length = 20)
    private String roomCode;

    @Column(nullable = false,length = 100)
    private String name;

    private int capacity;

    @Column(length = 100)
    private String description;
}
