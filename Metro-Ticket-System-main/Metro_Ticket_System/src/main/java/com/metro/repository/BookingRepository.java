package com.metro.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.metro.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Integer> {
	
}