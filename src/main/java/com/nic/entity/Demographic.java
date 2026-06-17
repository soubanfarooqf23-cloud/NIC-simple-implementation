package com.nic.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "demographic", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"first_name", "last_name", "date_of_birth", "mother_name", "father_name"})
})
@Data
public class Demographic {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long demographicId;
    
    @ManyToOne
    @JoinColumn(name = "tracking_id", nullable = false)
    private ApplicationInfo application;
    
    @Column(nullable = false)
    private String firstName;
    
    @Column(nullable = false)
    private String lastName;
    
    @Column(nullable = false)
    private LocalDate dateOfBirth;
    
    @Enumerated(EnumType.STRING)
    private Gender gender;
    
    private String motherName;
    private String fatherName;
    private LocalDateTime createdAt = LocalDateTime.now();
    
    public enum Gender {
        MALE, FEMALE, OTHER
    }
}
