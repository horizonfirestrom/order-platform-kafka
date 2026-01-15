package com.imran.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import com.imran.model.OrderCreatedEvent;

@Component
public class OrderEventProducer {

    private static final String TOPIC = "order.created";

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public OrderEventProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishOrderCreatedEvent(String orderId, OrderCreatedEvent event) {

        // Key = orderId → ensures ordering per order
        kafkaTemplate.send(TOPIC, orderId, event);
    }
}

