package com.metro.service;

import java.util.List;

import com.metro.dto.StationResponseDto;
import com.metro.entity.Station;

public interface StationService {

    Station addStation(Station station);

    List<StationResponseDto> getAllStations();
    
    List<Station> getAllStationsEntity();
}