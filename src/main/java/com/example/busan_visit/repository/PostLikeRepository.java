package com.example.busan_visit.repository;

import com.example.busan_visit.domain.PostLike;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PostLikeRepository extends JpaRepository<PostLike, Integer> {
    long countByPostId(Integer postId);
    boolean existsByPostIdAndUserId(Integer postId, Integer userId);
    Optional<PostLike> findByPostIdAndUserId(Integer postId, Integer userId);
}