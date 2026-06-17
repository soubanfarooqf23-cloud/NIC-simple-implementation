package com.nic.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "application_info")
@Data
public class ApplicationInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long trackingId;
    
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @ManyToOne
    @JoinColumn(name = "priority_id")
    private Priority priority;
    
    private BigDecimal fee = BigDecimal.ZERO;
    
    @Enumerated(EnumType.STRING)
    private AppStatus status = AppStatus.PENDING;
    
    private LocalDateTime createdAt = LocalDateTime.now();
    
    public enum AppStatus {
        PENDING, PROCESSING, APPROVED, REJECTED
    }
}
