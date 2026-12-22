
package com.cinebook.dto;

import java.time.LocalDateTime;

public class TicketCheckInResponse {

    private Long bookingId;
    private boolean valid;
    private boolean checkedIn;
    private String message;
    private String movieTitle;
    private String theatreName;
    private String screenName;
    private String showDate;
    private String showTime;
    private String seatNumbers;
    private LocalDateTime checkedInAt;

    public TicketCheckInResponse(
            Long bookingId,
            boolean valid,
            boolean checkedIn,
            String message,
            String movieTitle,
            String theatreName,
            String screenName,
            String showDate,
            String showTime,
            String seatNumbers,
            LocalDateTime checkedInAt) {

        this.bookingId = bookingId;
        this.valid = valid;
        this.checkedIn = checkedIn;
        this.message = message;
        this.movieTitle = movieTitle;
        this.theatreName = theatreName;
        this.screenName = screenName;
        this.showDate = showDate;
        this.showTime = showTime;
        this.seatNumbers = seatNumbers;
        this.checkedInAt = checkedInAt;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public boolean isValid() {
        return valid;
    }

    public boolean isCheckedIn() {
        return checkedIn;
    }

    public String getMessage() {
        return message;
    }

    public String getMovieTitle() {
        return movieTitle;
    }

    public String getTheatreName() {
        return theatreName;
    }

    public String getScreenName() {
        return screenName;
    }

    public String getShowDate() {
        return showDate;
    }

    public String getShowTime() {
        return showTime;
    }

    public String getSeatNumbers() {
        return seatNumbers;
    }

    public LocalDateTime getCheckedInAt() {
        return checkedInAt;
    }
}
