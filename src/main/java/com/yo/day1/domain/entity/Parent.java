package com.yo.day1.domain.entity;

import com.yo.day1.domain.AuditableEntity;
import com.yo.day1.domain.entity.enums.Gender;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.Data;

@Entity
@Data
@Table(name = "parents")
public class Parent extends AuditableEntity {


    @Column(nullable = false,name = "full_name")
    private String fullName;

    @Column(name = "phone_number",nullable = false)
    private String phoneNumber;

    @Email
    @Column(nullable = false,unique = true)
    private String email;

    @Column(columnDefinition = "TEXT",name = "address")
    private String address;

    @Enumerated(EnumType.STRING)
        private Gender gender = Gender.MALE;

    @Column(nullable = false,length = 50)
    private String relationship;


}
