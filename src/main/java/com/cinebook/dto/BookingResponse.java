
package com.cinebook.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

public class BookingResponse {

    private Long bookingId;
    private Long showId;

    private String movieTitle;
    private String posterUrl;
    private String theatreName;
    private String screenName;

    private LocalDate showDate;
    private LocalTime startTime;
    private LocalTime endTime;

    private List<String> seatNumbers;
    private BigDecimal totalAmount;
    private String status;
    private LocalDateTime bookingTime;
    private LocalDateTime expiresAt;

    public BookingResponse(
            Long bookingId,
            Long showId,
            String movieTitle,
            String posterUrl,
            String theatreName,
            String screenName,
            LocalDate showDate,
            LocalTime startTime,
            LocalTime endTime,
            List<String> seatNumbers,
            BigDecimal totalAmount,
            String status,
            LocalDateTime bookingTime,
            LocalDateTime expiresAt) {

        this.bookingId = bookingId;
        this.showId = showId;
        this.movieTitle = movieTitle;
        this.posterUrl = posterUrl;
        this.theatreName = theatreName;
        this.screenName = screenName;
        this.showDate = showDate;
        this.startTime = startTime;
        this.endTime = endTime;
        this.seatNumbers = seatNumbers;
        this.totalAmount = totalAmount;
        this.status = status;
        this.bookingTime = bookingTime;
        this.expiresAt = expiresAt;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public Long getShowId() {
        return showId;
    }

    public String getMovieTitle() {
        return movieTitle;
    }

    public String getPosterUrl() {
        return posterUrl;
    }

    public String getTheatreName() {
        return theatreName;
    }

    public String getScreenName() {
        return screenName;
    }

    public LocalDate getShowDate() {
        return showDate;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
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

    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }
}
