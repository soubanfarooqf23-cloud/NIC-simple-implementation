package com.nic.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "address")
@Data
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long addressId;
    
    @ManyToOne
    @JoinColumn(name = "tracking_id", nullable = false)
    private ApplicationInfo application;
    
    private String houseNumber;
    private String street;
    private String city;
    private String province;
    private String country;
    private String postalCode;
}
