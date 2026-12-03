package com.metro.service;

import java.util.List;

import com.metro.entity.Payment;

public interface PaymentService {

    List<Payment> getAllPayments();
    Payment makePayment(Integer bookingId); 
}