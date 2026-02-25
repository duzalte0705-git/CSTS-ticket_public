package com.company.ticket.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class TicketAlreadyClosedException extends RuntimeException {
    public TicketAlreadyClosedException(Long id) {
        super("Ticket " + id + " is already closed and immutable.");
    }
}
