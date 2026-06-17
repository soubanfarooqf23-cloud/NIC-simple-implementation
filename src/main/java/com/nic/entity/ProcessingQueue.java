package com.nic.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "processing_queue")
@Data
public class ProcessingQueue {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long pqId;
    
    @ManyToOne
    @JoinColumn(name = "tracking_id", nullable = false)
    private ApplicationInfo application;
    
    @Enumerated(EnumType.STRING)
    private QueueStatus status;
    
    private String stage;
    
    private LocalDateTime insertedAt = LocalDateTime.now();
    
    public enum QueueStatus {
        IN_QUEUE, PROCESSING, VERIFICATION, PRINTING, CLOSURE
    }
}
