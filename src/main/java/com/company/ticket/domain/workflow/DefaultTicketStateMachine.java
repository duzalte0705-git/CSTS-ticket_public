package com.company.ticket.domain.workflow;

import com.company.ticket.domain.model.TicketStatus;
import com.company.ticket.exception.InvalidTicketTransitionException;
import com.company.ticket.exception.TicketAlreadyClosedException;
import org.springframework.stereotype.Component;
import java.util.Map;
import java.util.Set;

@Component
public class DefaultTicketStateMachine implements TicketStateMachine {

    private static final Map<TicketStatus, Set<TicketStatus>> transitions = Map.of(TicketStatus.OPEN,
            Set.of(TicketStatus.IN_PROGRESS), TicketStatus.IN_PROGRESS,
            Set.of(TicketStatus.WAITING, TicketStatus.RESOLVED), TicketStatus.WAITING,
            Set.of(TicketStatus.IN_PROGRESS, TicketStatus.RESOLVED), TicketStatus.RESOLVED,
            Set.of(TicketStatus.CLOSED, TicketStatus.IN_PROGRESS), TicketStatus.CLOSED, Set.of());

    @Override
    public void assertTransition(TicketStatus from, TicketStatus to, String reason) {

        if (from == TicketStatus.CLOSED) {
            throw new TicketAlreadyClosedException(null);
        }

        if (!transitions.get(from).contains(to)) {
            throw new InvalidTicketTransitionException("Invalid transition");
        }

        if (from == TicketStatus.RESOLVED && to == TicketStatus.IN_PROGRESS && !"REOPENED_BY_AGENT".equals(reason)) {
            throw new InvalidTicketTransitionException("Reopen requires reason");
        }
    }
}
