// package com.company.ticket.domain.model;

// import jakarta.persistence.*;
// import lombok.Getter;
// import lombok.Setter;
// import java.time.Instant;
// import com.company.contracts.ticket.model.TicketPriority;
// import com.company.contracts.ticket.model.TicketStatus;

// @Entity
// @Table(name = "tickets")
// @Getter
// @Setter
// public class Ticket {

// @Id
// @GeneratedValue(strategy = GenerationType.IDENTITY)
// private Long id;

// private String title;

// private String description;

// @Enumerated(EnumType.STRING)
// private TicketStatus status;

// @Enumerated(EnumType.STRING)
// private TicketPriority priority;

// @Column(name = "created_by", nullable = false)
// private Long createdBy;

// @Column(name = "assigned_to")
// private Long assignedTo;

// private Instant createdAt;

// private Instant updatedAt;

// private Long updatedBy;

// @Version
// private Long version;

// }
