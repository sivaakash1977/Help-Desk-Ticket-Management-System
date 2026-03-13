package com.helpdesk.dto;

import com.helpdesk.entity.SLAStatus;
import com.helpdesk.entity.TicketStatus;

public class SlaResponse {

    private Long ticketId;
    private TicketStatus ticketStatus;
    private SLAStatus slaStatus;
    private String message;

    public SlaResponse(Long ticketId, TicketStatus ticketStatus,
                       SLAStatus slaStatus, String message) {
        this.ticketId = ticketId;
        this.ticketStatus = ticketStatus;
        this.slaStatus = slaStatus;
        this.message = message;
    }

    public Long getTicketId() {
        return ticketId;
    }

    public TicketStatus getTicketStatus() {
        return ticketStatus;
    }

    public SLAStatus getSlaStatus() {
        return slaStatus;
    }

    public String getMessage() {
        return message;
    }
}
