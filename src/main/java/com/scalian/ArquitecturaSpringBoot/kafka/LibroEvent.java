package com.scalian.ArquitecturaSpringBoot.kafka;

import java.time.Instant;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LibroEvent {

    private Long libroId;
    private String accion; // CREATED, UPDATED
    private Instant timestamp;
    private String libroTitulo;
}