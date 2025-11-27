package com.scalian.ArquitecturaSpringBoot.kafka;

import com.scalian.ArquitecturaSpringBoot.model.entity.Libro;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class LibroEventProducer {

    private static final Logger log = LoggerFactory.getLogger(LibroEventProducer.class);
    private static final String TOPIC = "libros-events";

    private final KafkaTemplate<String, LibroEvent> kafkaTemplate;

    public LibroEventProducer(KafkaTemplate<String, LibroEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    /**
     * Envía un evento de Libro al topic 'libros-events'
     * @param libro La entidad Libro recién creada (o actualizada)
     * @param accion La acción realizada (por ejemplo, "CREATED")
     */
    public void sendLibroEvent(Libro libro, String accion) {
        LibroEvent event = new LibroEvent(
                libro.getId(),
                accion,
                Instant.now(),
                libro.getTitulo()
        );

        kafkaTemplate.send(TOPIC, libro.getId().toString(), event)
                .whenComplete((result, ex) -> {
                    if (ex == null) {
                        log.info("-> Evento de Libro publicado. ID: {}, Acción: {}, Offset: {}",
                                libro.getId(), accion, result.getRecordMetadata().offset());
                    } else {
                        log.error("/!\\ Error al publicar evento de Libro ID {}: {}", libro.getId(), ex.getMessage());
                    }
                });
    }
}