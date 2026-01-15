package com.imran.service;

import org.springframework.stereotype.Service;

import com.imran.model.OrderCreatedEvent;
import com.imran.model.OrderRequest;
import com.imran.producer.OrderEventProducer;

import java.time.Instant;
import java.util.UUID;

@Service
public class OrderService {

    private final OrderEventProducer producer;

    public OrderService(OrderEventProducer producer) {
        this.producer = producer;
    }

    public String createOrder(OrderRequest request) {

        String orderId = UUID.randomUUID().toString();

        OrderCreatedEvent event = new OrderCreatedEvent();
        event.setOrderId(orderId);
        event.setAmount(request.getPrice() * request.getQuantity());
        event.setStatus("CREATED");
        event.setCreatedAt(Instant.now());

        producer.publishOrderCreatedEvent(orderId, event);

        return orderId;
    }
}

