package com.company.ticket.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.Instant;

import com.company.ticket.repository.TicketRepository;

import com.company.contracts.ticket.model.CreateTicketRequest;
import com.company.contracts.ticket.model.UpdateTicketRequest;
import com.company.contracts.ticket.model.TicketPriority;
import com.company.contracts.ticket.model.TicketStatus;
import com.company.ticket.client.InternalUserClient;
import com.company.ticket.domain.event.TicketStatusChangedEvent;
import com.company.ticket.domain.model.Ticket;
import com.company.ticket.domain.model.TicketTransition;
import com.company.ticket.domain.workflow.TicketStateMachine;
import com.company.ticket.exception.TicketNotFoundException;
import com.company.ticket.exception.InvalidTicketTransitionException;
import com.company.ticket.exception.TicketAlreadyClosedException;
import com.company.ticket.service.OutboxService;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository repository;
    private final InternalUserClient internalUserClient;
    private final TicketStateMachine stateMachine;
    private final InternalUserClient userClient;
    private final OutboxService outboxService;

    public Ticket createTicket(Long userId, CreateTicketRequest request) {

        Ticket ticket = new Ticket();

        ticket.setTitle(request.getTitle());
        ticket.setDescription(request.getDescription());
        // ticket.setPriority(TicketPriority.valueOf(request.getPriority()));
        ticket.setPriority(TicketPriority.valueOf(request.getPriority().name()));

        ticket.setStatus(TicketStatus.OPEN);
        ticket.setCreatedBy(userId);
        ticket.setCreatedAt(Instant.now());
        ticket.setUpdatedAt(Instant.now());
        ticket.setUpdatedBy(userId);

        return repository.save(ticket);
    }

    public Ticket getTicket(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Ticketnot found"));
    }

    public Ticket updateTicket(Long userId, Long id, UpdateTicketRequest request) {

        Ticket ticket = getTicket(id);

        // Ownership or assignment validation
        if (!ticket.getCreatedBy().equals(userId) && !userId.equals(ticket.getAssignedTo())) {
            throw new RuntimeException("Not allowed");
        }

        // ------------------------------
        // Assignment validation
        // ------------------------------
        if (request.getAssignedTo() != null) {

            if (!internalUserClient.userExists(request.getAssignedTo())) {
                throw new RuntimeException("Assigned user not found");
            }

            ticket.setAssignedTo(request.getAssignedTo());
        }

        if (request.getDescription() != null) {
            ticket.setDescription(request.getDescription());
        }

        ticket.setUpdatedBy(userId);
        ticket.setUpdatedAt(Instant.now());

        return repository.save(ticket);
    }

    @Transactional
    public Ticket transitionStatus(Long userId, Long ticketId, TicketStatus target, String reason,
            String correlationId) {

        Ticket ticket = repository.findById(ticketId).orElseThrow(TicketNotFoundException::new);

        stateMachine.validate(ticket.getStatus(), target, reason);

        TicketStatus old = ticket.getStatus();

        ticket.setStatus(target);
        ticket.setUpdatedBy(userId);
        ticket.setUpdatedAt(Instant.now());

        repository.save(ticket);

        // 🔥 Persist transition history
        TicketTransition transition = new TicketTransition();
        transition.setTicketId(ticketId);
        transition.setFromStatus(old.name());
        transition.setToStatus(target.name());
        transition.setChangedBy(userId);
        transition.setCorrelationId(correlationId);
        transition.setOccurredAt(Instant.now());

        transitionRepository.save(transition);

        // 🔥 Persist outbox event
        outboxService.storeEvent(new TicketStatusChangedEvent(ticketId, old, target, userId, correlationId));

        return ticket;
    }

}
