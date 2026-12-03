package com.metro.controllerAdmin;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.metro.dto.StationResponseDto;
import com.metro.entity.Station;
import com.metro.service.StationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/admin/stations")
@RequiredArgsConstructor
public class StationController {

    private final StationService stationService;

    @PostMapping
    public ResponseEntity<Station> add(@RequestBody Station station) {
        Station savedStation = stationService.addStation(station);
        return ResponseEntity.ok(savedStation);
    }

    @GetMapping
    public ResponseEntity<List<StationResponseDto>> getAll() {
        return ResponseEntity.ok(stationService.getAllStations());
    }
}
