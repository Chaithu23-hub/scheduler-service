package com.dev.orderemailnotification.repository;

import com.dev.orderemailnotification.entity.OrderStatus;
import com.dev.orderemailnotification.entity.Orders;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Orders,Long> {
    List<Orders> findByStatusAndReminderSentFalseAndCreatedAtBefore(
            OrderStatus status,
            LocalDateTime cutoffTime
    );
}
