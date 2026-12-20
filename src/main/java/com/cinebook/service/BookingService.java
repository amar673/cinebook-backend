
package com.cinebook.service;

import com.cinebook.dto.BookingRequest;
import com.cinebook.dto.BookingResponse;
import com.cinebook.entity.*;
import com.cinebook.repository.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import com.cinebook.exception.ResourceNotFoundException;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final BookingSeatRepository bookingSeatRepository;
    private final ShowRepository showRepository;
    private final ShowSeatRepository showSeatRepository;

    public BookingService(
            BookingRepository bookingRepository,
            BookingSeatRepository bookingSeatRepository,
            ShowRepository showRepository,
            ShowSeatRepository showSeatRepository) {

        this.bookingRepository = bookingRepository;
        this.bookingSeatRepository = bookingSeatRepository;
        this.showRepository = showRepository;
        this.showSeatRepository = showSeatRepository;
    }

    @Transactional
    public BookingResponse createBooking(BookingRequest request) {

        Long showId = request.getShowId();
        List<Long> requestedIds = request.getShowSeatIds();

        // Prevent duplicate seat IDs in one request.
        Set<Long> uniqueIds = new HashSet<>(requestedIds);

        if (uniqueIds.size() != requestedIds.size()) {
            throw new ResourceNotFoundException(
                    "Duplicate seat IDs are not allowed");
        }

        // Validate show.
        Show show = showRepository.findById(showId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Show not found with id: " + showId));

        // Lock requested seats in the database.
        List<ShowSeat> showSeats =
                showSeatRepository.findAllByIdsForUpdate(
                        requestedIds);

        if (showSeats.size() != requestedIds.size()) {
            throw new ResourceNotFoundException(
                    "One or more selected seats do not exist");
        }

        BigDecimal totalAmount = BigDecimal.ZERO;

        for (ShowSeat showSeat : showSeats) {

            // Every seat must belong to the requested show.
            if (!showSeat.getShow().getId().equals(showId)) {
                throw new ResourceNotFoundException(
                        "Selected seat does not belong to this show");
            }

            // Check availability.
            if (showSeat.getStatus() != SeatStatus.AVAILABLE) {
                throw new ResourceNotFoundException(
                        "Seat " +
                                showSeat.getSeat().getSeatNumber() +
                                " is not available");
            }

            totalAmount = totalAmount.add(showSeat.getPrice());
        }

        // Create booking.
        Booking booking = new Booking();

        booking.setShow(show);
        booking.setTotalAmount(totalAmount);
        booking.setStatus(BookingStatus.PENDING);
        booking.setBookingTime(LocalDateTime.now());

        Booking savedBooking =
                bookingRepository.save(booking);

        // Lock seats and create booking-seat relationships.
        for (ShowSeat showSeat : showSeats) {

            showSeat.setStatus(SeatStatus.LOCKED);

            BookingSeat bookingSeat = new BookingSeat();

            bookingSeat.setBooking(savedBooking);
            bookingSeat.setShowSeat(showSeat);

            bookingSeatRepository.save(bookingSeat);
        }

        return mapToResponse(savedBooking, showSeats);
    }

    @Transactional(readOnly = true)
    public BookingResponse getBookingById(Long bookingId) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Booking not found with id: " +
                                        bookingId));

        List<BookingSeat> bookingSeats =
                bookingSeatRepository.findByBookingId(bookingId);

        List<ShowSeat> showSeats = bookingSeats.stream()
                .map(BookingSeat::getShowSeat)
                .toList();

        return mapToResponse(booking, showSeats);
    }

    @Transactional(readOnly = true)
    public List<BookingResponse> getAllBookings() {

        return bookingRepository.findAll()
                .stream()
                .map(booking -> {

                    List<BookingSeat> bookingSeats =
                            bookingSeatRepository.findByBookingId(
                                    booking.getId());

                    List<ShowSeat> showSeats =
                            bookingSeats.stream()
                                    .map(BookingSeat::getShowSeat)
                                    .toList();

                    return mapToResponse(booking, showSeats);
                })
                .toList();
    }

    private BookingResponse mapToResponse(
            Booking booking,
            List<ShowSeat> showSeats) {

        List<String> seatNumbers = showSeats.stream()
                .map(showSeat ->
                        showSeat.getSeat().getSeatNumber())
                .toList();

        return new BookingResponse(
                booking.getId(),
                booking.getShow().getId(),
                seatNumbers,
                booking.getTotalAmount(),
                booking.getStatus().name(),
                booking.getBookingTime()
        );
    }
}
