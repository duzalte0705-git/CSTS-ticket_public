package com.company.ticket.application.port;

import com.company.ticket.domain.model.TicketAggregate;

import java.util.Optional;

public interface TicketRepositoryPort {

    Optional<TicketAggregate> findById(Long id);

    TicketAggregate save(TicketAggregate aggregate);
}