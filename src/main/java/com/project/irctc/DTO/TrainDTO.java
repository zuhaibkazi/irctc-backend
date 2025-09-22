package com.project.irctc.DTO;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;

public class TrainDTO {

    private int trainNumber;

    @NotEmpty(message = "name should not be empty")
    @Pattern(regexp ="^[A-Z][a-z]*(?:-[A-Z][a-z]*)*(?: [A-Z][a-z]*(?:-[A-Z][a-z]*)*)*$")
    private String name;
    private int coaches;

    private StationDTO sourceStation;

    private StationDTO destinationStation;

    private Long totalDistance;
    public StationDTO getSourceStation() {
        return sourceStation;
    }

    public void setSourceStation(StationDTO sourceStation) {
        this.sourceStation = sourceStation;
    }

    public StationDTO getDestinationStation() {
        return destinationStation;
    }

    public void setDestinationStation(StationDTO destinationStation) {
        this.destinationStation = destinationStation;
    }

    public int getTrainNumber() {
        return trainNumber;
    }

    public void setTrainNumber(int trainNumber) {
        this.trainNumber = trainNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCoaches() {
        return coaches;
    }

    public void setCoaches(int coaches) {
        this.coaches = coaches;
    }

    public Long getTotalDistance() {
        return totalDistance;
    }

    public void setTotalDistance(Long totalDistance) {
        this.totalDistance = totalDistance;
    }
}
