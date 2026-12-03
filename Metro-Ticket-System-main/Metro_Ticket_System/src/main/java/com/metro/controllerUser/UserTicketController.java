package com.metro.controllerUser;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.metro.entity.Ticket;
import com.metro.service.TicketService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/user/tickets")
@RequiredArgsConstructor
public class UserTicketController {

    private final TicketService ticketService;

    @PostMapping("/validate/{ticketId}")
    public ResponseEntity<Ticket> validateTicket(@PathVariable Integer ticketId) {
        return ResponseEntity.ok(ticketService.validateTicket(ticketId));
    }
}