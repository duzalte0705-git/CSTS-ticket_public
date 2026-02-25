package com.company.ticket.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(TicketNotFoundException.class)
    public ResponseEntity<?> notFound() {
        return ResponseEntity.status(404).body("Ticket not found");
    }

    @ExceptionHandler(InvalidTicketTransitionException.class)
    public ResponseEntity<?> invalid() {
        return ResponseEntity.status(409).body("Invalid transition");
    }
}