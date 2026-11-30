package com.practice.spring_payment_demo;

public class PaymentNotFoundException extends RuntimeException {

    public PaymentNotFoundException(Long id) {
        super("Payment with ID " + id + " was not found.");
    }

}
