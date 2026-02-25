package com.company.ticket.application.command;

import com.company.ticket.domain.model.TicketStatus;

public record TransitionTicketStatusCommand(Long ticketId, TicketStatus targetStatus, String reasonCode,
        String correlationId, String changedByUserId) {
}