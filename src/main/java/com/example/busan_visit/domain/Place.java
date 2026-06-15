package com.example.busan_visit.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Table(name = "place")
@Getter @Setter @NoArgsConstructor
public class Place {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    @Column(columnDefinition = "TEXT")
    private String summary;

    private String image;
    private String category;
    private String district;
    private Double lat;
    private Double lng;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}