package com.company.ticket.domain.workflow;

import com.company.ticket.domain.model.TicketStatus;
import com.company.ticket.exception.InvalidTicketTransitionException;
import com.company.ticket.exception.TicketAlreadyClosedException;
import org.springframework.stereotype.Component;
import java.util.Map;
import java.util.Set;

public interface TicketStateMachine {

    void assertTransition(TicketStatus current, TicketStatus target, String reasonCode);
}

// @Component
// public class TicketStateMachine {

// private static final Map<TicketStatus, Set<TicketStatus>> transitions =
// Map.of(TicketStatus.OPEN,
// Set.of(TicketStatus.IN_PROGRESS), TicketStatus.IN_PROGRESS,
// Set.of(TicketStatus.WAITING, TicketStatus.RESOLVED), TicketStatus.WAITING,
// Set.of(TicketStatus.IN_PROGRESS, TicketStatus.RESOLVED),
// TicketStatus.RESOLVED,
// Set.of(TicketStatus.CLOSED, TicketStatus.IN_PROGRESS), TicketStatus.CLOSED,
// Set.of());

// public void validate(TicketStatus from, TicketStatus to, String reason) {

// if (from == TicketStatus.CLOSED)
// throw new TicketAlreadyClosedException();

// if (!transitions.getOrDefault(from, Set.of()).contains(to))
// throw new InvalidTicketTransitionException();

// if (from == TicketStatus.RESOLVED && to == TicketStatus.IN_PROGRESS &&
// !"REOPENED_BY_AGENT".equals(reason))
// throw new InvalidTicketTransitionException();
// }
// }
