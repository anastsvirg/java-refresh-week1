package com.practice.spring_payment_demo;

import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByStatus(String status);

    List<Payment> findByAmountGreaterThan(BigDecimal amount);

    List<Payment> findByAmountBetween(BigDecimal biggerThan, BigDecimal smallerThan);
}
