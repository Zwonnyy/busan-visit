package com.example.busan_visit.repository;

import com.example.busan_visit.domain.Festival;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FestivalRepository extends JpaRepository<Festival, Integer> {
}