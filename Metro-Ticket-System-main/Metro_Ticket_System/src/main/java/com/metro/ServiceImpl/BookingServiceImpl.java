package com.metro.ServiceImpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.metro.dto.BookingRequestDto;
import com.metro.entity.Booking;
import com.metro.entity.Station;
import com.metro.entity.Ticket;
import com.metro.entity.User;
import com.metro.entity.UserWallet;
import com.metro.repository.BookingRepository;
import com.metro.repository.StationRepository;
import com.metro.repository.UserRepository;
import com.metro.repository.UserWalletRepository;
import com.metro.service.BookingService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final UserRepository userRepository;
    private final StationRepository stationRepository;
    private final BookingRepository bookingRepository;
    private final UserWalletRepository walletRepository;

    // ✅ STEP 1.1 – Constant Price Per KM
    private static final int PRICE_PER_KM = 5;

    @Override
    public Booking createBooking(BookingRequestDto dto) {

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Station source = stationRepository.findById(dto.getSourceStationId())
                .orElseThrow(() -> new RuntimeException("Source station not found"));

        Station destination = stationRepository.findById(dto.getDestinationStationId())
                .orElseThrow(() -> new RuntimeException("Destination station not found"));

        // ✅ STEP 1.2 – Dynamic Fare Calculation
        int distance = Math.abs(
                destination.getDistanceFromStart() -
                source.getDistanceFromStart()
        );

        int farePerPassenger = distance * PRICE_PER_KM;

        int totalAmount = farePerPassenger * dto.getPassengerCount();

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setSourceStation(source);
        booking.setDestinationStation(destination);
        booking.setTotalAmount(totalAmount);
        booking.setStatus("CREATED");

        List<Ticket> tickets = new ArrayList<>();

        for (int i = 0; i < dto.getPassengerCount(); i++) {
            Ticket ticket = new Ticket();
            ticket.setBooking(booking);
            ticket.setFare(farePerPassenger);
            ticket.setStatus("BOOKED");
            tickets.add(ticket);
        }

        booking.setTickets(tickets);

        return bookingRepository.save(booking);
    }

    @Override
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
    
    @Override
    @Transactional
    public String cancelBooking(Integer bookingId) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (!booking.getStatus().equals("PAID")) {
            throw new RuntimeException("Only PAID bookings can be cancelled");
        }

        // 🔹 Refund to Wallet
        Integer userId = booking.getUser().getId();

        UserWallet wallet = walletRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Wallet not found"));

        wallet.setBalance(wallet.getBalance() + booking.getTotalAmount());
        walletRepository.save(wallet);

        // 🔹 Update booking status
        booking.setStatus("CANCELLED");

        // 🔹 Cancel all tickets
        List<Ticket> tickets = booking.getTickets();
        for (Ticket ticket : tickets) {
            ticket.setStatus("CANCELLED");
        }

        bookingRepository.save(booking);

        return "Booking cancelled & amount refunded to wallet";
    }
    @Override
    public Page<Booking> getAllBookings(Pageable pageable) {
        return bookingRepository.findAll(pageable);
    }
}