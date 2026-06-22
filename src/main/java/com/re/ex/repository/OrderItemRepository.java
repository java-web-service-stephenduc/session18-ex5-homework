package com.re.ex.repository;

import com.re.ex.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    boolean existsByOrderUserIdAndProductId(Long userId, Long productId);
}
