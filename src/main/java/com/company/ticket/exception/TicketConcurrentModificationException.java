package com.company.ticket.exception;

public class TicketConcurrentModificationException extends RuntimeException {
    public TicketConcurrentModificationException() {
        super("Ticket was modified concurrently. Please retry.");
    }
}
