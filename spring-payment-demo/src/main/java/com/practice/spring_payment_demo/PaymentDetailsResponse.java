package com.practice.spring_payment_demo;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PaymentDetailsResponse {
    private final Long id;
    private final BigDecimal amount;
    private final String status;
    private final LocalDateTime createdAt;

    public PaymentDetailsResponse(Long id, BigDecimal amount, String status, LocalDateTime createdAt) {
        this.id = id;
        this.amount = amount;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return this.id;
    }

    public BigDecimal getAmount() {
        return this.amount;
    }

    public String getStatus() {
        return this.status;
    }

    public LocalDateTime getCreatedAt() {
        return this.createdAt;
    }
}
