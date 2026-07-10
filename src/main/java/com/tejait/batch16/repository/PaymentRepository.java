package com.tejait.batch16.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tejait.batch16.model.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Integer> {

}
