
package com.cinebook.repository;

import com.cinebook.entity.Booking;
import com.cinebook.entity.BookingStatus;

import jakarta.persistence.LockModeType;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
           SELECT b FROM Booking b
           WHERE b.id = :bookingId
           """)
    Optional<Booking> findByIdForUpdate(
            @Param("bookingId") Long bookingId
    );

    List<Booking> findByUserId(Long userId);

    boolean existsByShowId(Long showId);

    // Find pending bookings whose five-minute hold has expired.
    // The fallback handles older bookings without expiresAt.
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
           SELECT b FROM Booking b
           WHERE b.status = :status
           AND (
               (b.expiresAt IS NOT NULL AND b.expiresAt <= :now)
               OR
               (b.expiresAt IS NULL AND b.bookingTime <= :fallbackCutoff)
           )
           """)
    List<Booking> findExpiredPendingBookings(
            @Param("now") LocalDateTime now,
            @Param("fallbackCutoff") LocalDateTime fallbackCutoff,
            @Param("status") BookingStatus status
    );
}
