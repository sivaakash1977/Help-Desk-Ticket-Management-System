package com.helpdesk.service;

import com.helpdesk.dto.SlaResponse;
import com.helpdesk.entity.Ticket;
import com.helpdesk.entity.TicketStatus;

import java.util.List;

public interface TicketService {

    Ticket createTicket(Ticket ticket);

    Ticket resolveTicket(Long ticketId);

    List<Ticket> getAllTickets();

    List<Ticket> getTicketsByStatus(TicketStatus status);

    Ticket getTicketById(Long id);

    Ticket updateTicketStatus(Long id, TicketStatus status);

    void deleteTicket(Long id);

    // ✅ SLA CHECK
    SlaResponse checkSla(Long ticketId);
}
