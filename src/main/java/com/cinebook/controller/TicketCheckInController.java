
package com.cinebook.controller;

import com.cinebook.dto.TicketCheckInResponse;
import com.cinebook.service.TicketCheckInService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/tickets")
public class TicketCheckInController {

    private final TicketCheckInService ticketCheckInService;

    public TicketCheckInController(
            TicketCheckInService ticketCheckInService) {
        this.ticketCheckInService = ticketCheckInService;
    }

    @PostMapping("/check-in/{bookingId}")
    public TicketCheckInResponse checkInTicket(
            @PathVariable Long bookingId) {

        return ticketCheckInService.checkInTicket(bookingId);
    }
}
