
package com.cinebook.service;

import com.cinebook.dto.TicketCheckInResponse;
import com.cinebook.entity.Booking;
import com.cinebook.entity.BookingSeat;
import com.cinebook.repository.BookingRepository;
import com.cinebook.repository.BookingSeatRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TicketCheckInService {

    private final BookingRepository bookingRepository;
    private final BookingSeatRepository bookingSeatRepository;

    public TicketCheckInService(
            BookingRepository bookingRepository,
            BookingSeatRepository bookingSeatRepository) {

        this.bookingRepository = bookingRepository;
        this.bookingSeatRepository = bookingSeatRepository;
    }

    @Transactional
    public TicketCheckInResponse checkInTicket(Long bookingId) {

        // Lock the booking row to prevent simultaneous check-ins.
        Booking booking = bookingRepository
                .findByIdForUpdate(bookingId)
                .orElse(null);

        if (booking == null) {
            return new TicketCheckInResponse(
                    bookingId, false, false,
                    "Booking does not exist",
                    null, null, null, null, null, null, null
            );
        }

        if (booking.getStatus() == null
                || !booking.getStatus().name().equals("CONFIRMED")) {

            return new TicketCheckInResponse(
                    bookingId, false, false,
                    "Ticket is not confirmed",
                    null, null, null, null, null, null, null
            );
        }

        if (booking.isCheckedIn()) {
            return new TicketCheckInResponse(
                    bookingId, true, true,
                    "Ticket has already been checked in",
                    null, null, null, null, null, null,
                    booking.getCheckedInAt()
            );
        }

        // Mark the ticket as checked in.
        LocalDateTime checkedInAt = LocalDateTime.now();

        booking.setCheckedIn(true);
        booking.setCheckedInAt(checkedInAt);

        bookingRepository.save(booking);

        var show = booking.getShow();
        var screen = show.getScreen();

        String movieTitle = show.getMovie().getTitle();
        String theatreName = screen.getTheatre().getName();
        String screenName = screen.getName();

        String showDate = show.getShowDate().toString();

        String showTime = show.getStartTime()
                + " - " + show.getEndTime();

        List<BookingSeat> bookingSeats =
                bookingSeatRepository.findByBookingId(bookingId);

        String seatNumbers = bookingSeats.stream()
                .map(bs -> bs.getShowSeat().getSeat().getSeatNumber())
                .collect(Collectors.joining(", "));

        return new TicketCheckInResponse(
                bookingId,
                true,
                true,
                "Ticket checked in successfully",
                movieTitle,
                theatreName,
                screenName,
                showDate,
                showTime,
                seatNumbers,
                checkedInAt
        );
    }
}
