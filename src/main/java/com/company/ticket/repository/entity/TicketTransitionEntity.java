package com.company.ticket.repository.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "ticket_transition")
public class TicketTransitionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long ticketId;
    private String fromStatus;
    private String toStatus;
    private String changedByUserId;
    private String correlationId;
    private Instant occurredAt;
}