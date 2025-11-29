package com.scalian.events;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

@Component
public class OrderEventsConsumer {

    private static final Logger log = LoggerFactory.getLogger(OrderEventsConsumer.class);

    @KafkaListener(
            topics = "orders-events",
            groupId = "analytics-service",
            containerFactory = "orderEventsKafkaListenerContainerFactory"
    )
    public void listen(OrderEvent event, Acknowledgment ack) {

        try {
            // Simular procesamiento
            procesarEvento(event);
            // Hacer commit manual
            ack.acknowledge();
        } catch (Exception e) {
            log.error("Error procesando evento: {}", event, e);
            // No hacer ack -> el mensaje se reintentará
            throw e;
        }
    }



    // ============================
    // 🔥  SIMULACIÓN DE ERROR
    // ============================
    private void procesarEvento(OrderEvent event) {

        log.info("📊 Procesando evento: {}", event);

        // 🔥 Simular un error con orderId == 5 (o cualquier número que quieras)
        if (event.getOrderId() == 5L) {
            throw new RuntimeException("Error simulado en orderId = 5");
        }

        // Aquí iría la lógica real de analytics
        log.info("📈 EVENTO PROCESADO OK: orderId={}", event.getOrderId());
    }
}

