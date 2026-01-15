package com.imran.controller;

import org.springframework.web.bind.annotation.*;

import com.imran.model.OrderRequest;
import com.imran.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public String createOrder(@RequestBody OrderRequest request) {
        return orderService.createOrder(request);
    }
}
