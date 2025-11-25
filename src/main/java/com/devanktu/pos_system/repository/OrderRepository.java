package com.devanktu.pos_system.repository;

import com.devanktu.pos_system.domain.Order;
import com.devanktu.pos_system.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByCustomerId(Long customerId);
    List<Order> findByBranchId(Long branchId);
    List<Order> findByCashierId(Long cashierId);
    List<Order> findByBranchIdAndCreatedAtBetween(Long branchId, Instant from, Instant to);
    List<Order> findByCashierAndCreatedAtBetween(User cashier, Instant from, Instant to);
    List<Order> findTop5ByBranchIdOrderByCreatedAtDesc(Long branchId);

}
