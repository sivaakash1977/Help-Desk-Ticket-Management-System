package com.helpdesk.service;

import com.helpdesk.dto.EffortRequest;
import com.helpdesk.entity.Effort;
import com.helpdesk.entity.Ticket;
import com.helpdesk.repository.EffortRepository;
import com.helpdesk.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class EffortService {

    private final TicketRepository ticketRepository;
    private final EffortRepository effortRepository;

    public EffortService(TicketRepository ticketRepository, EffortRepository effortRepository) {
        this.ticketRepository = ticketRepository;
        this.effortRepository = effortRepository;
    }

    public Effort addEffort(Long ticketId, EffortRequest request) {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        Effort effort = new Effort();
        effort.setDescription(request.getDescription());
        effort.setCreatedAt(LocalDateTime.now());
        effort.setTicket(ticket);

        return effortRepository.save(effort);
    }

}
