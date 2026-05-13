package com.yuv.linkPulse.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "url_mapping")
@Getter
@Setter
@NoArgsConstructor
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
