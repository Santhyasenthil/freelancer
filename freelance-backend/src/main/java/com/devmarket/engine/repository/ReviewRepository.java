package com.devmarket.engine.repository;
import com.devmarket.engine.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ReviewRepository extends JpaRepository<Review, Long> { }