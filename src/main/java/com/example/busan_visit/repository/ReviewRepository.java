package com.example.busan_visit.repository;

import com.example.busan_visit.domain.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Integer> {
    List<Review> findByTargetTypeAndTargetIdOrderByCreatedAtDesc(String targetType, Integer targetId);
}