
package com.cinebook.controller;

import com.cinebook.dto.TicketVerificationResponse;
import com.cinebook.service.TicketVerificationService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/tickets")
public class TicketVerificationController {

    private final TicketVerificationService ticketVerificationService;

    public TicketVerificationController(
            TicketVerificationService ticketVerificationService
    ) {
        this.ticketVerificationService = ticketVerificationService;
    }

    @GetMapping("/verify/{bookingId}")
    public TicketVerificationResponse verifyTicket(
            @PathVariable Long bookingId
    ) {
        return ticketVerificationService.verifyTicket(bookingId);
    }
}
