package com.company.ticket.domain.model;

import java.time.Instant;

public class TicketAggregate {

    private Long id;
    private TicketStatus status;
    private Long version;
    private Instant lastTransitionAt;
    private Instant closedAt;

    public void transitionTo(TicketStatus newStatus) {

        this.status = newStatus;
        this.lastTransitionAt = Instant.now();

        if (newStatus == TicketStatus.CLOSED) {
            this.closedAt = Instant.now();
        }
    }

    public TicketStatus getStatus() {
        return status;
    }

    public Long getVersion() {
        return version;
    }

    public Long getId() {
        return id;
    }
}