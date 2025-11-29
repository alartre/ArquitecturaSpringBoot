package com.scalian.service;

import com.scalian.events.OrderEvent;
import com.scalian.model.entity.Order;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class OrderEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public OrderEventProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }


    public void sendOrderCreated(Order order) {
        OrderEvent event = new OrderEvent(order.getId(), "CREATED", Instant.now());
        kafkaTemplate.send("orders-events", order.getId().toString(), event);
    }
    public void sendOrderStatusChanged(Order order) {
        OrderEvent event = new OrderEvent(order.getId(), order.getStatus(), Instant.now());
        kafkaTemplate.send("orders-events", order.getId().toString(), event);
        System.out.println("Evento STATUS CHANGE: " + event);
    }
}
