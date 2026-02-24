package com.company.ticket.service;

import com.company.ticket.repository.entity.OutboxEventEntity;
import com.company.ticket.repository.OutboxRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.UUID;

@Service
public class OutboxService {

    private final OutboxRepository repository;
    private final ObjectMapper mapper;

    public void storeEvent(Object event) {

        OutboxEventEntity entity = new OutboxEventEntity();
        entity.setId(UUID.randomUUID());
        entity.setEventType(event.getClass().getSimpleName());
        entity.setPayload(mapper.writeValueAsString(event));
        entity.setStatus("PENDING");
        entity.setCreatedAt(Instant.now());

        repository.save(entity);
    }
}
