package com.re.ex.repository;

import com.re.ex.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByProductIdOrderByCreatedDateDesc(Long productId);
    boolean existsByUserIdAndProductId(Long userId, Long productId);
}
