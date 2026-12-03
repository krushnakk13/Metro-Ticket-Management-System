package com.metro.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.metro.entity.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, Integer> {
	
}