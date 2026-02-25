package com.company.ticket.domain.model;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
public class TicketTransition {
    private Long ticketId;
    private String fromStatus;
    private String toStatus;
    private Long changedBy;
    private String correlationId;
    private Instant occurredAt;
}
