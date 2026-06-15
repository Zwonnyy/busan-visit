package com.example.busan_visit.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "review")
@Getter @NoArgsConstructor
public class Review {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private SiteUser user;

    @Column(name = "target_type", length = 10)
    private String targetType;

    @Column(name = "target_id")
    private Integer targetId;

    @Column(columnDefinition = "TEXT")
    private String content;

    private Integer rating;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public Review(SiteUser user, String targetType, Integer targetId, String content, Integer rating) {
        this.user = user;
        this.targetType = targetType;
        this.targetId = targetId;
        this.content = content;
        this.rating = rating;
        this.createdAt = LocalDateTime.now();
    }
}