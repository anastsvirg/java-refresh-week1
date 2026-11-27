package com.practice.spring_payment_demo;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private final PaymentMethod paymentMethod;
    private final PaymentRepository paymentRepository;

    public PaymentService(@Qualifier("cashPayment") PaymentMethod paymentMethod, PaymentRepository paymentRepository) {
        this.paymentMethod = paymentMethod;
        this.paymentRepository = paymentRepository;
    }

    public void processPayment(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Invalid amount!");
        }
        paymentMethod.pay(amount);
        Payment payment = new Payment(BigDecimal.valueOf(amount), "SUCCESS");
        paymentRepository.save(payment);
    }

    public String getStatus() {
        return "Payment service is available";
    }

}
