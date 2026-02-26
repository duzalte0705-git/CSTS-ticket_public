package com.company.ticket.mapper;

import com.company.contracts.ticket.model.TicketPriority;
import com.company.contracts.ticket.model.TicketStatus;
import com.company.contracts.ticket.model.CreateTicketRequest;
import com.company.contracts.ticket.model.UpdateTicketRequest;
import com.company.ticket.domain.model.Ticket;
import com.company.contracts.ticket.model.TicketResponse;

import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;

import org.springframework.stereotype.Component;

@Component
public class TicketMapper {

    /*
     * ============================ REQUEST → DOMAIN ============================
     */

    public TicketPriority toDomainPriority(TicketPriority priority) {

        if (priority == null) {
            return null;
        }

        return TicketPriority.valueOf(priority.name());
    }

    public TicketStatus toDomainStatus(TicketStatus status) {

        if (status == null) {
            return null;
        }

        return TicketStatus.valueOf(status.name());
    }

    /*
     * ============================ DOMAIN → RESPONSE ============================
     */

    public TicketResponse toResponse(Ticket ticket) {

        TicketResponse response = new TicketResponse();

        response.setId(ticket.getId());
        response.setTitle(ticket.getTitle());
        response.setDescription(ticket.getDescription());

        response.setStatus(TicketStatus.valueOf(ticket.getStatus().name()));

        response.setPriority(TicketPriority.valueOf(ticket.getPriority().name()));

        response.setCreatedBy(ticket.getCreatedBy());
        response.setAssignedTo(ticket.getAssignedTo());
        response.setCreatedAt(toOffsetDateTime(ticket.getCreatedAt()));
        response.setUpdatedAt(toOffsetDateTime(ticket.getUpdatedAt()));
        response.setUpdatedBy(ticket.getUpdatedBy());

        return response;
    }

    /*
     * ============================ TIME CONVERSION ============================
     */

    private OffsetDateTime toOffsetDateTime(Instant instant) {
        return instant == null ? null : instant.atOffset(ZoneOffset.UTC);
    }
}
