package com.dev.orderemailnotification.scheduler;

import com.dev.orderemailnotification.entity.OrderStatus;
import com.dev.orderemailnotification.entity.Orders;
import com.dev.orderemailnotification.repository.OrderRepository;
import com.dev.orderemailnotification.service.EmailService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
@Component
public class OrderReminderScheduler {

    private final OrderRepository orderRepository;
    private final EmailService emailService;

    public OrderReminderScheduler(OrderRepository orderRepository, EmailService emailService) {
        this.orderRepository = orderRepository;
        this.emailService = emailService;
    }

    @Scheduled(fixedRate = 10*60*1000)
    public void sendPendingOrderReminders(){

        LocalDateTime cutoffTime = LocalDateTime.now().minusMinutes(2);
        System.out.println("Method Executed");

        List<Orders> pendingOrders =
                orderRepository.findByStatusAndReminderSentFalseAndCreatedAtBefore(
                        OrderStatus.PENDING,cutoffTime);

        for(Orders order:pendingOrders){
            Long orderId = order.getOrderId();
            String email = order.getEmail();
            emailService.sendOrderRemainderEmail(orderId,email);
            order.setReminderSent(true);
            orderRepository.save(order);
        }
    }

}
