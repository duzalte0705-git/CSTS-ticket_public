package com.company.ticket.repository;
import com.company.ticket.domain.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
public interface TicketRepository
        extends JpaRepository<Ticket, Long> {
}
