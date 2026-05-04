package com.yuv.linkPulse.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "url_mapping")
public class UrlMapping {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "long_url",nullable = false)
    private String longUrl;
    @Column(name = "short_code",unique = true)
    private String shortCode;
    @Column(name = "created_at")
    private LocalDateTime createdAt=LocalDateTime.now();
}
