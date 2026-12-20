
package com.cinebook.dto;

import java.math.BigDecimal;

public class SeatResponse {

    private Long id;
    private String seatNumber;
    private String seatRow;
    private String seatType;
    private BigDecimal price;
    private Long screenId;
    private String screenName;

    public SeatResponse(
            Long id,
            String seatNumber,
            String seatRow,
            String seatType,
            BigDecimal price,
            Long screenId,
            String screenName) {

        this.id = id;
        this.seatNumber = seatNumber;
        this.seatRow = seatRow;
        this.seatType = seatType;
        this.price = price;
        this.screenId = screenId;
        this.screenName = screenName;
    }

    public Long getId() {
        return id;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public String getSeatRow() {
        return seatRow;
    }

    public String getSeatType() {
        return seatType;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Long getScreenId() {
        return screenId;
    }

    public String getScreenName() {
        return screenName;
    }
}
