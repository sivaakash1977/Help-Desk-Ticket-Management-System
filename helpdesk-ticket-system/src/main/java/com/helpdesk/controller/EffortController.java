package com.helpdesk.controller;

import com.helpdesk.entity.Effort;
import com.helpdesk.entity.Ticket;
import com.helpdesk.repository.EffortRepository;
import com.helpdesk.repository.TicketRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tickets")
public class EffortController {

    private final TicketRepository ticketRepository;
    private final EffortRepository effortRepository;

    public EffortController(TicketRepository ticketRepository,
                            EffortRepository effortRepository) {
        this.ticketRepository = ticketRepository;
        this.effortRepository = effortRepository;
    }

    // ✅ ADD EFFORT TO A TICKET
    @PostMapping("/{id}/efforts")
    public Effort addEffort(@PathVariable Long id,
                            @RequestBody Effort effort) {

        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        effort.setTicket(ticket);
        return effortRepository.save(effort);
    }
}
