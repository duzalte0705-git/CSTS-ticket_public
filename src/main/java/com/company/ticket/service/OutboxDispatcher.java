package com.company.ticket.service;

import com.company.ticket.repository.entity.OutboxEventEntity;
import com.company.ticket.repository.OutboxRepository;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class OutboxDispatcher {

    private final OutboxRepository repository;
    private final KafkaTemplate<String, String> kafkaTemplate;

    @Scheduled(fixedDelayString = "${ticket.outbox.dispatch-interval-ms}")
    public void dispatch() {

        List<OutboxEventEntity> events = repository.findTop100ByStatusOrderByCreatedAt("PENDING");

        for (OutboxEventEntity event : events) {

            kafkaTemplate.send("ticket.status.changed.v1", event.getPayload());

            event.setStatus("PUBLISHED");
            repository.save(event);
        }
    }
}
