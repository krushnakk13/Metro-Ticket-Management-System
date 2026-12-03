package com.metro.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.metro.entity.Station;

public interface StationRepository extends JpaRepository<Station, Integer> {
	
}


