package com.dev.orderemailnotification.service;

import com.dev.orderemailnotification.dto.request.OrderRequestDto;
import com.dev.orderemailnotification.entity.OrderStatus;
import com.dev.orderemailnotification.entity.Orders;
import com.dev.orderemailnotification.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.lang.annotation.Retention;
import java.time.LocalDateTime;

@Service
public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public String createOrder(OrderRequestDto requestDto){
        Orders order=Orders.builder()
                .email(requestDto.getEmail())
                .productName(requestDto.getProductName())
                .quantity(requestDto.getQuantity())
                .createdAt(LocalDateTime.now())
                .status(OrderStatus.PENDING)
                .reminderSent(false)
                .build();

        orderRepository.save(order);

        return "Order Created Succesfully";
    }
}
