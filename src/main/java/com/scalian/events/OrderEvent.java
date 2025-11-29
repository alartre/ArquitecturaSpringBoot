package com.scalian.events;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.Instant;

@Data
@AllArgsConstructor
public class OrderEvent {
    private Long orderId;
    private String status;
    private Instant timestamp;
}