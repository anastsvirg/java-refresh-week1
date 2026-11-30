package com.practice.spring_payment_demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.ResponseEntity;

@RestController
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping("/payment/status")
    public String getPaymentStatus() {
        return paymentService.getStatus();
    }

    @PostMapping("/payment/process")
    public ResponseEntity<PaymentResponse> setPaymentStatus(@Valid @RequestBody PaymentRequest paymentRequest) {
        Double amount = paymentRequest.getAmount();
        if (!Double.isFinite(amount)) {
            return ResponseEntity.badRequest().build();
        }
        paymentService.processPayment(amount);
        PaymentResponse response = new PaymentResponse(
                "SUCCESS",
                amount,
                "Payment request processed");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/payments")
    public ResponseEntity<List<PaymentDetailsResponse>> getAllPaymentDetails(
            @RequestParam(required = false) String status, @RequestParam(required = false) BigDecimal minAmount,
            @RequestParam(required = false) BigDecimal maxAmount) {
        if ((status != null && (maxAmount != null || minAmount != null)) || (maxAmount != null && minAmount == null)) {
            return ResponseEntity.badRequest().build();
        } else if (status != null) {
            return ResponseEntity.ok(paymentService.getPaymentsByStatus(status));
        } else if (maxAmount != null && minAmount != null) {
            return ResponseEntity.ok(paymentService.getPaymentsBetweenAmounts(minAmount, maxAmount));
        } else if (minAmount != null) {
            return ResponseEntity.ok(paymentService.getPaymentsAboveAmount(minAmount));
        }

        return ResponseEntity.ok(paymentService.getAllPayments());
    }

    @GetMapping("/payments/{id}")
    public ResponseEntity<PaymentDetailsResponse> getPaymentDetails(@PathVariable Long id) {
        return ResponseEntity.ok(paymentService.getPaymentById(id));
    }

}
