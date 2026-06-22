package com.re.ex.repository;

import com.re.ex.entity.Order;
import com.re.ex.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserOrderByCreatedDateDesc(User user);
    List<Order> findAllByOrderByCreatedDateDesc();

    @Query("SELECT COALESCE(SUM(o.totalMoney), 0) FROM Order o WHERE o.createdDate BETWEEN :start AND :end")
    BigDecimal sumTotalMoneyBetween(@Param("start") LocalDateTime start, @Param("end") LocalDateTime end);

    @Query("SELECT COUNT(o) FROM Order o WHERE o.createdDate BETWEEN :start AND :end")
    Long countByCreatedDateBetween(@Param("start") LocalDateTime start, @Param("end") LocalDateTime end);
}
