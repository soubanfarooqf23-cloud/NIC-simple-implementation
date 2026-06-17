package com.nic.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;

@Entity
@Table(name = "fee")
@Data
public class Fee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long feeId;
    
    @Column(nullable = false)
    private BigDecimal feeAmount = BigDecimal.ZERO;
    
    @ManyToOne
    @JoinColumn(name = "priority_id", nullable = false)
    private Priority priority;
    
    @ManyToOne
    @JoinColumn(name = "tracking_id", nullable = false)
    private ApplicationInfo application;
}
