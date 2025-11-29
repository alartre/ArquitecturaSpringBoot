package com.scalian.service;

import com.scalian.model.entity.Order;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderEventProducer eventProducer;

    public OrderService(OrderEventProducer eventProducer) {
        this.eventProducer = eventProducer;
    }

    public Order createOrder(Order order) {
        order.setStatus("CREATED");

        // enviar evento a Kafka
        eventProducer.sendOrderCreated(order);

        return order;
    }

    public Order updateStatus(Long id, String newStatus) {
        Order order = new Order();
        order.setId(id);
        order.setStatus(newStatus);

        // 👉 publicar evento de estado
        eventProducer.sendOrderStatusChanged(order);

        return order;
    }
}
