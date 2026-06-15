package com.example.busan_visit.repository;

import com.example.busan_visit.domain.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Integer> {
}