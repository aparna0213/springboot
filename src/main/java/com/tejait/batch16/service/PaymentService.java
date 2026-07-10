package com.tejait.batch16.service;

import com.tejait.batch16.model.Payment;

public interface PaymentService {

    Payment savePayment(Payment payment);

    Payment findById(int paymentId);
}