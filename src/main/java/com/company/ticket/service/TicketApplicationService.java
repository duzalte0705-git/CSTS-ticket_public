package com.company.ticket.service;

import com.company.ticket.domain.model.TicketAggregate;
import com.company.ticket.domain.model.TicketStatus;
import com.company.ticket.domain.workflow.TicketStateMachine;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.company.ticket.repository.TicketRepository;
import com.company.ticket.repository.entity.TicketEntity;

import lombok.NoArgsConstructor;

import com.company.ticket.application.command.TransitionTicketStatusCommand;
import com.company.ticket.application.port.DomainEventPublisherPort;
import com.company.ticket.application.port.TicketRepositoryPort;
import com.company.ticket.domain.event.TicketStatusChangedEvent;
import java.time.Instant;

import com.company.ticket.service.OutboxService;
import com.company.ticket.exception.InvalidTicketTransitionException;
import com.company.ticket.exception.TicketAlreadyClosedException;
import com.company.ticket.exception.TicketNotFoundException;

import java.util.Set;
import java.util.Map;
import java.util.Optional;
import java.util.HashMap;
import java.util.HashSet;

@Service
public class TicketApplicationService {

    private final TicketRepository repository;
    private final TicketStateMachine stateMachine;
    private final OutboxService outboxService;
    private final DomainEventPublisherPort eventPublisher;

    public TicketApplicationService(TicketRepositoryPort repository, TicketStateMachine stateMachine,
            DomainEventPublisherPort eventPublisher) {
        this.repository = repository;
        this.stateMachine = stateMachine;
        this.eventPublisher = eventPublisher;
    }

    @Transactional
    public void transition(Long ticketId, TicketStatus target, String reason, String userId, String correlationId) {

        TicketEntity ticket = repository.findById(ticketId).orElseThrow();

        stateMachine.assertTransition(ticket.getStatus(), target, reason);

        TicketStatus old = ticket.getStatus();
        ticket.setStatus(target);
        ticket.setLastTransitionAt(Instant.now());

        repository.save(ticket);

        outboxService.storeEvent(new TicketStatusChangedEvent(ticketId, old, target, userId, correlationId));
    }

    @Transactional
    public void transitionStatus(TransitionTicketStatusCommand command) {

        TicketAggregate ticket = repository.findById(command.ticketId()).orElseThrow(TicketNotFoundException::new);

        stateMachine.assertTransition(ticket.getStatus(), command.targetStatus(), command.reasonCode());

        ticket.transitionTo(command.targetStatus());

        repository.save(ticket);

        // Phase 3.2 plug point
        eventPublisher.publishAfterCommit(List.of(new TicketStatusChangedEvent(ticket.getId(), command.targetStatus(),
                command.changedByUserId(), command.correlationId())));
    }

}
