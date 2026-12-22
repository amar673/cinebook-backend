
package com.cinebook.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class AdminBookingResponse {

    private Long bookingId;
    private Long userId;
    private String customerEmail;
    private Long showId;
    private String movieTitle;
    private String theatreName;
    private String screenName;
    private BigDecimal totalAmount;
    private String status;
    private LocalDateTime bookingTime;

    public AdminBookingResponse(
            Long bookingId,
            Long userId,
            String customerEmail,
            Long showId,
            String movieTitle,
            String theatreName,
            String screenName,
            BigDecimal totalAmount,
            String status,
            LocalDateTime bookingTime) {

        this.bookingId = bookingId;
        this.userId = userId;
        this.customerEmail = customerEmail;
        this.showId = showId;
        this.movieTitle = movieTitle;
        this.theatreName = theatreName;
        this.screenName = screenName;
        this.totalAmount = totalAmount;
        this.status = status;
        this.bookingTime = bookingTime;
    }

    public Long getBookingId() { return bookingId; }
    public Long getUserId() { return userId; }
    public String getCustomerEmail() { return customerEmail; }
    public Long getShowId() { return showId; }
    public String getMovieTitle() { return movieTitle; }
    public String getTheatreName() { return theatreName; }
    public String getScreenName() { return screenName; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public String getStatus() { return status; }
    public LocalDateTime getBookingTime() { return bookingTime; }
}
