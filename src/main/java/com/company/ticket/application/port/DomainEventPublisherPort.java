package com.company.ticket.application.port;

import java.util.List;

public interface DomainEventPublisherPort {
    void publishAfterCommit(List<Object> events);
}