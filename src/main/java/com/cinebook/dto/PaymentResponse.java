
package com.cinebook.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PaymentResponse {

    private Long paymentId;
    private Long bookingId;
    private BigDecimal amount;
    private String status;
    private String paymentMethod;
    private String transactionReference;
    private LocalDateTime paymentTime;

    public PaymentResponse(
            Long paymentId,
            Long bookingId,
            BigDecimal amount,
            String status,
            String paymentMethod,
            String transactionReference,
            LocalDateTime paymentTime) {

        this.paymentId = paymentId;
        this.bookingId = bookingId;
        this.amount = amount;
        this.status = status;
        this.paymentMethod = paymentMethod;
        this.transactionReference = transactionReference;
        this.paymentTime = paymentTime;
    }

    public Long getPaymentId() {
        return paymentId;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public String getTransactionReference() {
        return transactionReference;
    }

    public LocalDateTime getPaymentTime() {
        return paymentTime;
    }
}
