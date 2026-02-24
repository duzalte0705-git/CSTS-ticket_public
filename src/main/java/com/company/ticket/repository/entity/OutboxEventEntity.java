package com.company.ticket.repository.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "event_outbox")
public class OutboxEventEntity {

    @Id
    private UUID id;

    private String eventType;

    @Column(columnDefinition = "jsonb")
    private String payload;

    private String status;
    private Instant createdAt;
}
