package com.metro.ServiceImpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.metro.dto.StationResponseDto;
import com.metro.entity.Station;
import com.metro.repository.StationRepository;
import com.metro.service.StationService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StationServiceImpl implements StationService {

    private final StationRepository stationRepository;

    @Override
    public Station addStation(Station station) {
        return stationRepository.save(station);
    }

    @Override
    public List<StationResponseDto> getAllStations() {

        List<Station> stations = stationRepository.findAll();

        List<StationResponseDto> responseList = new ArrayList<>();

        for (Station station : stations) {

            StationResponseDto dto = new StationResponseDto();

            dto.setId(station.getId());
            dto.setStationName(station.getStationName());
            dto.setLineName(station.getLineName());
            dto.setDistanceFromStart(station.getDistanceFromStart());

            responseList.add(dto);
        }

        return responseList;
    }
    @Override
    public List<Station> getAllStationsEntity() {
        return stationRepository.findAll();
    }
}