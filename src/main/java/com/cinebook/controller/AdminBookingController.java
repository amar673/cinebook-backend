
package com.cinebook.controller;

import com.cinebook.dto.AdminBookingResponse;
import com.cinebook.service.AdminBookingService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin/bookings")
public class AdminBookingController {

    private final AdminBookingService adminBookingService;

    public AdminBookingController(AdminBookingService adminBookingService) {
        this.adminBookingService = adminBookingService;
    }

    @GetMapping
    public List<AdminBookingResponse> getAllBookings() {
        return adminBookingService.getAllBookings();
    }

    @GetMapping("/{bookingId}")
    public AdminBookingResponse getBookingById(
            @PathVariable Long bookingId) {
        return adminBookingService.getBookingById(bookingId);
    }
}
