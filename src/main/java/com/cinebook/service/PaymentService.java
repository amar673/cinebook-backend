
package com.cinebook.service;

import com.cinebook.dto.PaymentRequest;
import com.cinebook.dto.PaymentResponse;
import com.cinebook.entity.*;
import com.cinebook.repository.*;
import com.cinebook.exception.ResourceNotFoundException;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final BookingRepository bookingRepository;
    private final BookingSeatRepository bookingSeatRepository;
    private final ShowSeatRepository showSeatRepository;
    private final UserRepository userRepository;

    public PaymentService(
            PaymentRepository paymentRepository,
            BookingRepository bookingRepository,
            BookingSeatRepository bookingSeatRepository,
            ShowSeatRepository showSeatRepository,
            UserRepository userRepository) {

        this.paymentRepository = paymentRepository;
        this.bookingRepository = bookingRepository;
        this.bookingSeatRepository = bookingSeatRepository;
        this.showSeatRepository = showSeatRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public PaymentResponse processPayment(PaymentRequest request) {

        Booking booking = bookingRepository
                .findByIdForUpdate(request.getBookingId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Booking not found with id: "
                                        + request.getBookingId()));

        validateBookingOwnership(booking);

        if (booking.getStatus() != BookingStatus.PENDING) {
            throw new ResourceNotFoundException(
                    "Booking is not pending. Current status: "
                            + booking.getStatus());
        }

        if (paymentRepository.existsByBookingId(booking.getId())) {
            throw new ResourceNotFoundException(
                    "Payment already exists for this booking");
        }

        List<BookingSeat> bookingSeats =
                bookingSeatRepository.findByBookingId(booking.getId());

        if (bookingSeats.isEmpty()) {
            throw new ResourceNotFoundException(
                    "No seats found for this booking");
        }

        List<Long> showSeatIds = bookingSeats.stream()
                .map(item -> item.getShowSeat().getId())
                .sorted()
                .toList();

        List<ShowSeat> showSeats =
                showSeatRepository.findAllByIdsForUpdate(showSeatIds);

        if (showSeats.size() != showSeatIds.size()) {
            throw new ResourceNotFoundException(
                    "One or more booking seats were not found");
        }

        // Check expiry before accepting payment.
        LocalDateTime now = LocalDateTime.now();

        LocalDateTime expiryTime = booking.getExpiresAt() != null
                ? booking.getExpiresAt()
                : booking.getBookingTime().plusMinutes(5);

        if (!now.isBefore(expiryTime)) {

            for (ShowSeat seat : showSeats) {
                if (seat.getStatus() == SeatStatus.LOCKED) {
                    seat.setStatus(SeatStatus.AVAILABLE);
                }
            }

            booking.setStatus(BookingStatus.CANCELLED);

            return new PaymentResponse(
                    null,
                    booking.getId(),
                    booking.getTotalAmount(),
                    "EXPIRED",
                    request.getPaymentMethod(),
                    null,
                    now
            );
        }

        // Verify seats are still locked.
        for (ShowSeat seat : showSeats) {

            if (seat.getStatus() != SeatStatus.LOCKED) {
                throw new ResourceNotFoundException(
                        "A booking seat is no longer locked");
            }
        }

        Payment payment = new Payment();

        payment.setBooking(booking);
        payment.setAmount(booking.getTotalAmount());
        payment.setPaymentMethod(
                request.getPaymentMethod().trim());
        payment.setPaymentTime(now);
        payment.setStatus(PaymentStatus.PENDING);

        Payment savedPayment = paymentRepository.save(payment);

        // Development-only simulated payment gateway result.
        if (Boolean.TRUE.equals(request.getSimulateSuccess())) {

            savedPayment.setStatus(PaymentStatus.SUCCESS);

            savedPayment.setTransactionReference(
                    "TXN-" +
                            UUID.randomUUID()
                                    .toString()
                                    .substring(0, 12)
                                    .toUpperCase());

            booking.setStatus(BookingStatus.CONFIRMED);

            // Confirmed ticket: seats are permanently booked.
            for (ShowSeat seat : showSeats) {
                seat.setStatus(SeatStatus.BOOKED);
            }

        } else {

            savedPayment.setStatus(PaymentStatus.FAILED);

            savedPayment.setTransactionReference(
                    "FAILED-" +
                            UUID.randomUUID()
                                    .toString()
                                    .substring(0, 12)
                                    .toUpperCase());

            booking.setStatus(BookingStatus.FAILED);

            // Failed payment: release the temporary hold.
            for (ShowSeat seat : showSeats) {
                seat.setStatus(SeatStatus.AVAILABLE);
            }
        }

        Payment finalPayment = paymentRepository.save(savedPayment);

        return mapToResponse(finalPayment);
    }

    private void validateBookingOwnership(Booking booking) {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        if (booking.getUser() == null ||
                !booking.getUser().getEmail().equalsIgnoreCase(email)) {

            throw new ResourceNotFoundException(
                    "Booking not found with id: " + booking.getId());
        }
    }

    @Transactional(readOnly = true)
    public PaymentResponse getPaymentById(Long paymentId) {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Payment not found with id: " + paymentId));

        validateBookingOwnership(payment.getBooking());

        return mapToResponse(payment);
    }

    @Transactional(readOnly = true)
    public PaymentResponse getPaymentByBookingId(Long bookingId) {

        Payment payment = paymentRepository.findByBookingId(bookingId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Payment not found for booking: " + bookingId));

        validateBookingOwnership(payment.getBooking());

        return mapToResponse(payment);
    }

    private PaymentResponse mapToResponse(Payment payment) {

        return new PaymentResponse(
                payment.getId(),
                payment.getBooking().getId(),
                payment.getAmount(),
                payment.getStatus().name(),
                payment.getPaymentMethod(),
                payment.getTransactionReference(),
                payment.getPaymentTime()
        );
    }
}
