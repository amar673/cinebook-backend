
package com.cinebook.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class BookingResponse {

    private Long bookingId;
    private Long showId;
    private List<String> seatNumbers;
    private BigDecimal totalAmount;
    private String status;
    private LocalDateTime bookingTime;

    public BookingResponse(
            Long bookingId,
            Long showId,
            List<String> seatNumbers,
            BigDecimal totalAmount,
            String status,
            LocalDateTime bookingTime) {

        this.bookingId = bookingId;
        this.showId = showId;
        this.seatNumbers = seatNumbers;
        this.totalAmount = totalAmount;
        this.status = status;
        this.bookingTime = bookingTime;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public Long getShowId() {
        return showId;
    }

    public List<String> getSeatNumbers() {
        return seatNumbers;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getBookingTime() {
        return bookingTime;
    }
}
