package com.test1.gestione_ordini.kafka.model;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record ProductEvent(
        UUID eventId,
        ProductEventType eventType,
        Instant occurredAt,
        Long productId,
        String name,
        String category,
        BigDecimal price
) {
}
