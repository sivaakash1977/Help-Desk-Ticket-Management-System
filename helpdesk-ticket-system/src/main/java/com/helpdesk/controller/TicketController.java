package com.helpdesk.controller;

import com.helpdesk.dto.SlaResponse;
import com.helpdesk.entity.SLAStatus;
import com.helpdesk.entity.Ticket;
import com.helpdesk.service.TicketService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    // 1️⃣ Create Ticket
    @PostMapping
    public Ticket createTicket(@RequestBody Ticket ticket) {
        return ticketService.createTicket(ticket);
    }

    // 2️⃣ Resolve Ticket  ✅ THIS FIXES YOUR ERROR
    @PutMapping("/{id}/resolve")
    public Ticket resolveTicket(@PathVariable Long id) {
        return ticketService.resolveTicket(id);
    }

    // 3️⃣ Get All Tickets
    @GetMapping
    public List<Ticket> getAllTickets() {
        return ticketService.getAllTickets();
    }

    // 4️⃣ Get Ticket by ID
    @GetMapping("/{id}")
    public Ticket getTicketById(@PathVariable Long id) {
        return ticketService.getTicketById(id);
    }

    // 5️⃣ Check SLA
    @GetMapping("/{id}/sla")
    public SlaResponse checkSla(@PathVariable Long id) {
        return ticketService.checkSla(id);
    }
}
