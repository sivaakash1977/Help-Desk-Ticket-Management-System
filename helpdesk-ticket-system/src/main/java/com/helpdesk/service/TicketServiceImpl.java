package com.helpdesk.service;

import com.helpdesk.dto.SlaResponse;
import com.helpdesk.entity.*;
import com.helpdesk.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TicketServiceImpl implements TicketService {

    private final TicketRepository ticketRepository;

    public TicketServiceImpl(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    @Override
    public Ticket createTicket(Ticket ticket) {

        // ✅ SYSTEM decides priority
        ticket.setPriority(calculatePriority(ticket.getIssueType()));

        ticket.setStatus(TicketStatus.OPEN);
        ticket.setSlaStatus(SLAStatus.WITHIN_SLA);
        ticket.setCreatedAt(LocalDateTime.now());

        return ticketRepository.save(ticket);
    }

    @Override
    public Ticket resolveTicket(Long ticketId) {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        ticket.setStatus(TicketStatus.RESOLVED);
        ticket.setResolvedAt(LocalDateTime.now());

        // SLA evaluated at resolve time
        ticket.setSlaStatus(evaluateSla(ticket));

        return ticketRepository.save(ticket);
    }

    // ================= SLA CHECK =================
    @Override
    public SlaResponse checkSla(Long ticketId) {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        // ✅ If resolved → show resolved message
        if (ticket.getStatus() == TicketStatus.RESOLVED) {
            return new SlaResponse(
                    ticket.getId(),
                    ticket.getStatus(),
                    ticket.getSlaStatus(),
                    "Ticket resolved successfully"
            );
        }

        // ✅ If still open → calculate SLA
        SLAStatus status = evaluateSla(ticket);

        return new SlaResponse(
                ticket.getId(),
                ticket.getStatus(),
                status,
                status == SLAStatus.WITHIN_SLA
                        ? "Ticket is within SLA"
                        : "Ticket has breached SLA"
        );
    }

    // ================= HELPERS =================

    private Priority calculatePriority(String issueType) {

        if (issueType == null) return Priority.MEDIUM;

        String issue = issueType.toLowerCase();

        if (issue.contains("network")
                || issue.contains("server")
                || issue.contains("laptop")) {
            return Priority.HIGH;
        }

        if (issue.contains("software")
                || issue.contains("application")
                || issue.contains("install")) {
            return Priority.MEDIUM;
        }

        if (issue.contains("password")
                || issue.contains("access")) {
            return Priority.LOW;
        }

        return Priority.MEDIUM;
    }

    private SLAStatus evaluateSla(Ticket ticket) {

        long slaHours;

        switch (ticket.getPriority()) {
            case HIGH -> slaHours = 4;
            case MEDIUM -> slaHours = 8;
            case LOW -> slaHours = 24;
            default -> slaHours = 24;
        }

        long hoursTaken = Duration.between(
                ticket.getCreatedAt(),
                ticket.getResolvedAt() != null
                        ? ticket.getResolvedAt()
                        : LocalDateTime.now()
        ).toHours();

        return hoursTaken <= slaHours
                ? SLAStatus.WITHIN_SLA
                : SLAStatus.SLA_BREACHED;
    }

    // ================= BASIC CRUD =================

    @Override
    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    @Override
    public List<Ticket> getTicketsByStatus(TicketStatus status) {
        return ticketRepository.findByStatus(status);
    }

    @Override
    public Ticket getTicketById(Long id) {
        return ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));
    }

    @Override
    public Ticket updateTicketStatus(Long id, TicketStatus status) {
        Ticket ticket = getTicketById(id);
        ticket.setStatus(status);
        return ticketRepository.save(ticket);
    }

    @Override
    public void deleteTicket(Long id) {
        ticketRepository.deleteById(id);
    }
}
