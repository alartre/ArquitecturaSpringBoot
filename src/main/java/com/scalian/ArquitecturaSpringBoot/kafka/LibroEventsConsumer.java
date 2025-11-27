package com.scalian.ArquitecturaSpringBoot.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

@Component
public class LibroEventsConsumer {

    private static final Logger log = LoggerFactory.getLogger(LibroEventsConsumer.class);
    private static final Long FAILING_LIBRO_ID = 5L;

    @KafkaListener(topics = "libros-events", groupId = "analytics-service")
    public void listen(LibroEvent event, Acknowledgment ack) {
        log.info("⚙️ AnalyticsService - Recibido mensaje para Libro ID: {}", event.getLibroId());

        try {
            procesarEvento(event);

            // Si se procesa bien, se hace el commit manual
            ack.acknowledge();
            log.info("-> AnalyticsService - Commit manual de offset para Libro ID: {}", event.getLibroId());

        } catch (Exception e) {
            log.error("/!\\ AnalyticsService - Error procesando Libro ID {}. No se hace ACK, se reintentará al reiniciar.",
                    event.getLibroId(), e);
            // Al lanzar la excepción sin hacer ack, el offset no avanza.
            // Esto asegura que al reiniciar el servicio, Kafka re-lea el mensaje desde ese offset.
            throw new RuntimeException("Fallo en el procesamiento de evento de Libro.", e);
        }
    }

    private void procesarEvento(LibroEvent event) {
        // ---- SIMULACIÓN DE FALLO ----
        if (event.getLibroId() != null && event.getLibroId().equals(FAILING_LIBRO_ID)) {
            log.error("/!\\ SIMULACIÓN: Fallo forzado para Libro ID {}", event.getLibroId());
            throw new RuntimeException("Error simulado: ID de libro bloqueado.");
        }

        log.info("-> AnalyticsService - Procesado: Libro ID {} ('{}') con acción {}",
                event.getLibroId(), event.getLibroTitulo(), event.getAccion());
    }
}