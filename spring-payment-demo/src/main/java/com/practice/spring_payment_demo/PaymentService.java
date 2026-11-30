package com.practice.spring_payment_demo;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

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

    private PaymentDetailsResponse toResponse(Payment payment) {
        return new PaymentDetailsResponse(payment.getId(), payment.getAmount(), payment.getStatus(),
                payment.getCreatedAt());
    }

    public List<PaymentDetailsResponse> getAllPayments() {
        List<Payment> payments = paymentRepository.findAll();
        List<PaymentDetailsResponse> paymentDTOs = new ArrayList<>();
        for (Payment payment : payments) {
            paymentDTOs.add(toResponse(payment));
        }
        return paymentDTOs;
    }

    public PaymentDetailsResponse getPaymentById(Long id) {
        return toResponse(paymentRepository.findById(id)
                .orElseThrow(() -> new PaymentNotFoundException(id)));
    }

}
