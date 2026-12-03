package com.metro.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.metro.dto.BookingRequestDto;
import com.metro.entity.Booking;

public interface BookingService {

	Booking createBooking(BookingRequestDto request);

	List<Booking> getAllBookings();

	String cancelBooking(Integer bookingId);

	Page<Booking> getAllBookings(Pageable pageable);
}