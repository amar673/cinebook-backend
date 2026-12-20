
package com.cinebook.dto;

import java.math.BigDecimal;

public class ShowSeatResponse {

    private Long id;
    private Long showId;
    private Long seatId;
    private String seatNumber;
    private String seatRow;
    private String seatType;
    private String status;
    private BigDecimal price;

    public ShowSeatResponse(
            Long id,
            Long showId,
            Long seatId,
            String seatNumber,
            String seatRow,
            String seatType,
            String status,
            BigDecimal price) {

        this.id = id;
        this.showId = showId;
        this.seatId = seatId;
        this.seatNumber = seatNumber;
        this.seatRow = seatRow;
        this.seatType = seatType;
        this.status = status;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public Long getShowId() {
        return showId;
    }

    public Long getSeatId() {
        return seatId;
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

    public String getStatus() {
        return status;
    }

    public BigDecimal getPrice() {
        return price;
    }
}
