package com.metro.service;

import java.util.List;

import com.metro.entity.Ticket;

public interface TicketService {

    List<Ticket> getAllTickets();
    Ticket validateTicket(Integer ticketId);
}