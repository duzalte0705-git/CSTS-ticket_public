package com.company.ticket.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.company.ticket.domain.model.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
}
