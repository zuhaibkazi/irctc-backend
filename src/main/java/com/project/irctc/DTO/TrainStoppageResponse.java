package com.project.irctc.DTO;

import java.time.LocalTime;

public record TrainStoppageResponse(
        Long id,
        String trainName,
        String stationName,
        Integer stationOrder,
        LocalTime arrivalTime,
        LocalTime departureTime,
        Integer haltMinutes,
        Integer distanceFromSource
) {

    public static TrainStoppageResponse from(TrainRouteDTO trainRouteDTO){
        return new TrainStoppageResponse(
                trainRouteDTO.getId(),
                trainRouteDTO.getTrain().getName(),
                trainRouteDTO.getStation().getName(),
                trainRouteDTO.getStationOrder(),
                trainRouteDTO.getArrivalTime(),
                trainRouteDTO.getDepartureTime(),
                trainRouteDTO.getHaltMinutes(),
                trainRouteDTO.getDistanceFromSource()
        );
    }
}
