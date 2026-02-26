package com.company.ticket.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
public class InternalServiceUnavailableException extends RuntimeException {

    public InternalServiceUnavailableException(String message, Throwable cause) {
        super(message, cause);
    }
}
