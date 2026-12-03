package com.metro.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.metro.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Integer> {
	
}
