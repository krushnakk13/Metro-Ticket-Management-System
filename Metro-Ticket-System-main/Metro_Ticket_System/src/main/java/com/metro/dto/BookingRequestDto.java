package com.metro.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookingRequestDto {

    private Integer userId;
    private Integer sourceStationId;
    private Integer destinationStationId;
    private Integer passengerCount;
}