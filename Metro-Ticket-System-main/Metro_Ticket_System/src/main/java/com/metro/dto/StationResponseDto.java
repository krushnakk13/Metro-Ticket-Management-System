package com.metro.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class StationResponseDto {

    private Integer id;
    private String stationName;
    private String lineName;
    private Integer distanceFromStart;
}