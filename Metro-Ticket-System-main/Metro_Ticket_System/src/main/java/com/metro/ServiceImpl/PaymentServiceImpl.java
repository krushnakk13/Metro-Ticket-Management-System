package com.metro.ServiceImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.metro.entity.Booking;
import com.metro.entity.Payment;
import com.metro.repository.BookingRepository;
import com.metro.repository.PaymentRepository;
import com.metro.service.PaymentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final BookingRepository bookingRepository;
    private final PaymentRepository paymentRepository;

    @Override
    public Payment makePayment(Integer bookingId) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        Payment payment = new Payment();
        payment.setAmount(booking.getTotalAmount());
        payment.setStatus("SUCCESS");
        payment.setBooking(booking);

        booking.setStatus("PAID");

        booking.getTickets().forEach(ticket ->
                ticket.setStatus("CONFIRMED")
        );

        return paymentRepository.save(payment);
    }

    @Override
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }
}