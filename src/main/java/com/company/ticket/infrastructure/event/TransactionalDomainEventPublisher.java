package com.company.ticket.infrastructure.event;

import com.company.ticket.application.port.DomainEventPublisherPort;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import java.util.List;

@Component
public class TransactionalDomainEventPublisher implements DomainEventPublisherPort {

    private final ApplicationEventPublisher publisher;

    public TransactionalDomainEventPublisher(ApplicationEventPublisher publisher) {
        this.publisher = publisher;
    }

    @Override
    public void publishAfterCommit(List<Object> events) {

        if (TransactionSynchronizationManager.isActualTransactionActive()) {

            TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
                @Override
                public void afterCommit() {
                    events.forEach(publisher::publishEvent);
                }
            });
        }
    }
}