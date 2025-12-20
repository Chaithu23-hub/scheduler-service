package com.dev.orderemailnotification.controller;

import com.dev.orderemailnotification.dto.request.OrderRequestDto;
import com.dev.orderemailnotification.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/order")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<String> createOrder(@RequestBody OrderRequestDto orderRequestDto){
        String order = orderService.createOrder(orderRequestDto);
        return ResponseEntity.ok().body(order);
    }

}
