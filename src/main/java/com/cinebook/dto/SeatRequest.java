
package com.cinebook.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public class SeatRequest {

    @NotBlank(message = "Seat number is required")
    @Size(max = 10, message = "Seat number cannot exceed 10 characters")
    private String seatNumber;

    @NotBlank(message = "Seat row is required")
    @Size(max = 5, message = "Seat row cannot exceed 5 characters")
    private String seatRow;

    @NotBlank(message = "Seat type is required")
    private String seatType;

    @NotNull(message = "Seat price is required")
    @DecimalMin(value = "0.01", message = "Seat price must be greater than zero")
    private BigDecimal price;

    @NotNull(message = "Screen ID is required")
    @Positive(message = "Screen ID must be positive")
    private Long screenId;

    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public String getSeatRow() {
        return seatRow;
    }

    public void setSeatRow(String seatRow) {
        this.seatRow = seatRow;
    }

    public String getSeatType() {
        return seatType;
    }

    public void setSeatType(String seatType) {
        this.seatType = seatType;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Long getScreenId() {
        return screenId;
    }

    public void setScreenId(Long screenId) {
        this.screenId = screenId;
    }
}

