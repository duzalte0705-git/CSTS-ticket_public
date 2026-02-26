package com.company.ticket.controller;

import com.company.ticket.domain.model.Ticket;
import com.company.ticket.mapper.TicketMapper;
import com.company.contracts.ticket.model.CreateTicketRequest;
import com.company.contracts.ticket.model.TicketResponse;
import com.company.ticket.service.TicketService;
import lombok.RequiredArgsConstructor;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import com.company.contracts.ticket.api.TicketsApi;

@RestController
@RequiredArgsConstructor
public class TicketController implements TicketsApi {

    private final TicketService ticketService;
    private final TicketMapper ticketMapper;

    @Override
    public ResponseEntity<TicketResponse> createTicket(Long xUserId, CreateTicketRequest request) {

        Ticket ticket = ticketService.createTicket(xUserId, request);
        // ✅ mapping delegated to mapper
        // return ResponseEntity.ok(ticketMapper.toResponse(ticket));
        return ResponseEntity.created(URI.create("/tickets/" + ticket.getId())).body(ticketMapper.toResponse(ticket));
    }
}
