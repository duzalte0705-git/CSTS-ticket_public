package com.company.ticket.infrastructure.persistence;

import com.company.ticket.application.port.TicketRepositoryPort;
import com.company.ticket.domain.model.TicketAggregate;
import com.company.ticket.mapper.TicketMapper;
import com.company.ticket.repository.TicketRepository;
import com.company.ticket.repository.entity.TicketEntity;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class JpaTicketRepositoryAdapter implements TicketRepositoryPort {

    private final TicketRepository repository;
    private final TicketMapper mapper;

    public JpaTicketRepositoryAdapter(TicketRepository repository, TicketMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Optional<TicketAggregate> findById(Long id) {
        return repository.findById(id).map(mapper::toAggregate);
    }

    @Override
    public TicketAggregate save(TicketAggregate aggregate) {
        TicketEntity entity = mapper.toEntity(aggregate);
        return mapper.toAggregate(repository.save(entity));
    }
}
