package com.pack.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "property_owner")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PropertyOwner {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 15)
    private String number;

    @Column(nullable = false, length = 100)
    private String name;

    private String image;

    @Column(name = "latitude")
    private String lat;

    @Column(name = "longitude")
    private String lng;

    @Column(length = 255)
    private String address;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "last_login")
    private LocalDateTime lastLogin;

    private boolean verified;

    private boolean locked;

    private boolean approved;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
