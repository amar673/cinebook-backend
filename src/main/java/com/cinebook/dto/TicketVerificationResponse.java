
package com.cinebook.dto;

public class TicketVerificationResponse {

    private Long bookingId;
    private boolean valid;
    private String message;
    private String movieTitle;
    private String theatreName;
    private String screenName;
    private String showDate;
    private String showTime;
    private String seatNumbers;

    public TicketVerificationResponse(
            Long bookingId,
            boolean valid,
            String message,
            String movieTitle,
            String theatreName,
            String screenName,
            String showDate,
            String showTime,
            String seatNumbers
    ) {
        this.bookingId = bookingId;
        this.valid = valid;
        this.message = message;
        this.movieTitle = movieTitle;
        this.theatreName = theatreName;
        this.screenName = screenName;
        this.showDate = showDate;
        this.showTime = showTime;
        this.seatNumbers = seatNumbers;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public boolean isValid() {
        return valid;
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
}
