
package com.cinebook.service;

import com.cinebook.entity.*;
import com.cinebook.repository.*;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingExpiryService {

    private final BookingRepository bookingRepository;
    private final BookingSeatRepository bookingSeatRepository;
    private final ShowSeatRepository showSeatRepository;

    public BookingExpiryService(
            BookingRepository bookingRepository,
            BookingSeatRepository bookingSeatRepository,
            ShowSeatRepository showSeatRepository) {

        this.bookingRepository = bookingRepository;
        this.bookingSeatRepository = bookingSeatRepository;
        this.showSeatRepository = showSeatRepository;
    }

    // Check for expired bookings every second.
    @Scheduled(fixedDelay = 1000)
    @Transactional
    public void releaseExpiredBookings() {

        LocalDateTime now = LocalDateTime.now();

        List<Booking> expiredBookings =
                bookingRepository.findExpiredPendingBookings(
                        now,
                        now.minusMinutes(5),
                        BookingStatus.PENDING
                );

        for (Booking booking : expiredBookings) {

            List<BookingSeat> bookingSeats =
                    bookingSeatRepository.findByBookingId(
                            booking.getId());

            for (BookingSeat bookingSeat : bookingSeats) {

                ShowSeat seat = bookingSeat.getShowSeat();

                if (seat.getStatus() == SeatStatus.LOCKED) {
                    seat.setStatus(SeatStatus.AVAILABLE);
                    showSeatRepository.save(seat);
                }
            }

            booking.setStatus(BookingStatus.CANCELLED);
            bookingRepository.save(booking);
        }
    }
}
