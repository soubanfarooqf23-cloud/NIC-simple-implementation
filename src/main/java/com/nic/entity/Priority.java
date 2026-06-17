package com.nic.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "priority")
@Data
public class Priority {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long priorityId;
    
    @Column(unique = true, nullable = false)
    private String pName;
}
