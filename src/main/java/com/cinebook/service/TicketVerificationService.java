
package com.cinebook.service;

import com.cinebook.dto.TicketVerificationResponse;
import com.cinebook.entity.Booking;
import com.cinebook.entity.BookingSeat;
import com.cinebook.repository.BookingRepository;
import com.cinebook.repository.BookingSeatRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TicketVerificationService {

    private final BookingRepository bookingRepository;
    private final BookingSeatRepository bookingSeatRepository;

    public TicketVerificationService(
            BookingRepository bookingRepository,
            BookingSeatRepository bookingSeatRepository
    ) {
        this.bookingRepository = bookingRepository;
        this.bookingSeatRepository = bookingSeatRepository;
    }

    @Transactional(readOnly = true)
    public TicketVerificationResponse verifyTicket(Long bookingId) {

        // Step 1: Find the booking
        Booking booking = bookingRepository.findById(bookingId)
                .orElse(null);

        // Step 2: Check whether booking exists
        if (booking == null) {
            return new TicketVerificationResponse(
                    bookingId,
                    false,
                    "Booking does not exist",
                    null,
                    null,
                    null,
                    null,
                    null,
                    null
            );
        }

        // Step 3: Check booking status
        if (booking.getStatus() == null ||
                !booking.getStatus().name().equals("CONFIRMED")) {

            return new TicketVerificationResponse(
                    bookingId,
                    false,
                    "Ticket is not confirmed",
                    null,
                    null,
                    null,
                    null,
                    null,
                    null
            );
        }

        // Step 4: Get show and theatre details
        var show = booking.getShow();
        var screen = show.getScreen();

        String movieTitle = show.getMovie().getTitle();
        String theatreName = screen.getTheatre().getName();
        String screenName = screen.getName();

        String showDate = show.getShowDate().toString();

        String showTime = show.getStartTime()
                + " - " + show.getEndTime();

        // Step 5: Retrieve booked seats
        List<BookingSeat> bookingSeats =
                bookingSeatRepository.findByBookingId(bookingId);

        String seatNumbers = bookingSeats.stream()
                .map(bookingSeat ->
                        bookingSeat.getShowSeat()
                                .getSeat()
                                .getSeatNumber())
                .collect(Collectors.joining(", "));

        // Step 6: Return verified ticket
        return new TicketVerificationResponse(
                bookingId,
                true,
                "Ticket is valid",
                movieTitle,
                theatreName,
                screenName,
                showDate,
                showTime,
                seatNumbers
        );
    }
}
