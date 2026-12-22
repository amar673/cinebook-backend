
package com.cinebook.service;

import com.cinebook.dto.BookingRequest;
import com.cinebook.dto.BookingResponse;
import com.cinebook.entity.*;
import com.cinebook.repository.*;
import com.cinebook.exception.ResourceNotFoundException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.core.context.SecurityContextHolder;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final BookingSeatRepository bookingSeatRepository;
    private final ShowRepository showRepository;
    private final ShowSeatRepository showSeatRepository;
    private final UserRepository userRepository;

    public BookingService(
            BookingRepository bookingRepository,
            BookingSeatRepository bookingSeatRepository,
            ShowRepository showRepository,
            ShowSeatRepository showSeatRepository,
            UserRepository userRepository) {

        this.bookingRepository = bookingRepository;
        this.bookingSeatRepository = bookingSeatRepository;
        this.showRepository = showRepository;
        this.showSeatRepository = showSeatRepository;
        this.userRepository = userRepository;
    }

    // Get currently authenticated database user
    private User getCurrentUser() {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        return userRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Authenticated user not found"));
    }

    // Create booking for logged-in user
    @Transactional
    public BookingResponse createBooking(BookingRequest request) {

        User currentUser = getCurrentUser();

        Long showId = request.getShowId();
        List<Long> requestedIds = request.getShowSeatIds();

        // Prevent duplicate seat IDs
        Set<Long> uniqueIds = new HashSet<>(requestedIds);

        if (uniqueIds.size() != requestedIds.size()) {
            throw new ResourceNotFoundException(
                    "Duplicate seat IDs are not allowed");
        }

        // Validate show
        Show show = showRepository.findById(showId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Show not found with id: " + showId));

        // Lock requested seats
        List<ShowSeat> showSeats =
                showSeatRepository.findAllByIdsForUpdate(
                        requestedIds);

        if (showSeats.size() != requestedIds.size()) {
            throw new ResourceNotFoundException(
                    "One or more selected seats do not exist");
        }

        BigDecimal totalAmount = BigDecimal.ZERO;

        // Validate seats and calculate amount
        for (ShowSeat showSeat : showSeats) {

            if (!showSeat.getShow().getId().equals(showId)) {
                throw new ResourceNotFoundException(
                        "Selected seat does not belong to this show");
            }

            if (showSeat.getStatus() != SeatStatus.AVAILABLE) {
                throw new ResourceNotFoundException(
                        "Seat " +
                                showSeat.getSeat().getSeatNumber() +
                                " is not available");
            }

            totalAmount = totalAmount.add(showSeat.getPrice());
        }

        // Create booking
        Booking booking = new Booking();

        booking.setUser(currentUser);
        booking.setShow(show);
        booking.setTotalAmount(totalAmount);
        booking.setStatus(BookingStatus.PENDING);
        booking.setBookingTime(LocalDateTime.now());

        Booking savedBooking = bookingRepository.save(booking);

        // Lock seats and create booking-seat relationships
        for (ShowSeat showSeat : showSeats) {

            showSeat.setStatus(SeatStatus.LOCKED);

            BookingSeat bookingSeat = new BookingSeat();

            bookingSeat.setBooking(savedBooking);
            bookingSeat.setShowSeat(showSeat);

            bookingSeatRepository.save(bookingSeat);
        }

        return mapToResponse(savedBooking, showSeats);
    }

    // Get one booking, only if it belongs to logged-in user
    @Transactional(readOnly = true)
    public BookingResponse getBookingById(Long bookingId) {

        User currentUser = getCurrentUser();

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Booking not found with id: " + bookingId));

        if (booking.getUser() == null ||
                !booking.getUser().getId().equals(currentUser.getId())) {

            throw new ResourceNotFoundException(
                    "Booking not found with id: " + bookingId);
        }

        List<BookingSeat> bookingSeats =
                bookingSeatRepository.findByBookingId(bookingId);

        List<ShowSeat> showSeats = bookingSeats.stream()
                .map(BookingSeat::getShowSeat)
                .toList();

        return mapToResponse(booking, showSeats);
    }

    // Get only logged-in user's bookings
    @Transactional(readOnly = true)
    public List<BookingResponse> getAllBookings() {

        User currentUser = getCurrentUser();

        return bookingRepository.findByUserId(currentUser.getId())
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

    // Convert entity into response DTO

    private BookingResponse mapToResponse(
            Booking booking,
            List<ShowSeat> showSeats) {

        // Get show details
        Show show = booking.getShow();

        // Get movie details
        String movieTitle = show.getMovie().getTitle();

        // Get screen details
        Screen screen = show.getScreen();

        String screenName = screen.getName();

        // Get theatre details
        String theatreName = screen.getTheatre().getName();

        // Get selected seat numbers
        List<String> seatNumbers = showSeats.stream()
                .map(showSeat ->
                        showSeat.getSeat().getSeatNumber())
                .toList();

        // Return complete booking response
        return new BookingResponse(
                booking.getId(),
                show.getId(),
                movieTitle,
                theatreName,
                screenName,
                show.getShowDate(),
                show.getStartTime(),
                show.getEndTime(),
                seatNumbers,
                booking.getTotalAmount(),
                booking.getStatus().name(),
                booking.getBookingTime()
        );
    }

}
