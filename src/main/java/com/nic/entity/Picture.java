package com.nic.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "picture")
@Data
public class Picture {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long pictureId;
    
    @ManyToOne
    @JoinColumn(name = "tracking_id", nullable = false)
    private ApplicationInfo application;
    
    @Lob
    @Column(nullable = false)
    private byte[] pictureContent;
}
