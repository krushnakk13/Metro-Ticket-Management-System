package com.metro.ServiceImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.metro.entity.Ticket;
import com.metro.repository.TicketRepository;
import com.metro.service.TicketService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TicketServiceImpl implements TicketService {

    private final TicketRepository ticketRepository;

    @Override
    public Ticket validateTicket(Integer ticketId) {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        if (!ticket.getStatus().equals("CONFIRMED")) {
            throw new RuntimeException("Ticket not valid for entry");
        }

        ticket.setStatus("USED");
        return ticketRepository.save(ticket);
    }

    @Override
    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }
}