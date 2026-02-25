package com.company.ticket.domain.event;

import java.time.Instant;

public interface DomainEvent {
    Instant occurredAt();
}