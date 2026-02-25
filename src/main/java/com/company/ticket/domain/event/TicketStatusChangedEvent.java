package com.company.ticket.domain.event;

import java.time.Instant;

public record TicketStatusChangedEvent(Long ticketId, Object newStatus, String changedBy, String correlationId,
        Instant occurredAt) implements DomainEvent {

    public TicketStatusChangedEvent(Long ticketId, Object newStatus, String changedBy, String correlationId) {
        this(ticketId, newStatus, changedBy, correlationId, Instant.now());
    }
}
