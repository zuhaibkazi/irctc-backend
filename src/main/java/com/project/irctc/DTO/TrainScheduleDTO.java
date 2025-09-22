package com.project.irctc.DTO;

import com.project.irctc.Entity.Station;
import jakarta.annotation.Nullable;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalTime;


public class TrainScheduleDTO {


    private Long id;
    @NotNull(message = "train's id is a must")
    private int trainNumber;
    @NotNull(message = "date  is a must")
    private LocalDate runDate;
    @NotNull(message = "availableSeats is a must")
    private Integer availableSeats;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getTrainNumber() {
        System.out.println("in gettr of trainschdl getting trainNo");
        return trainNumber;
    }

    public void setTrainNumber(int trainId) {
        this.trainNumber= trainId;
    }

    public LocalDate getRunDate() {
        return runDate;
    }

    public void setRunDate(LocalDate runDate) {
        this.runDate = runDate;
    }

    public Integer getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(Integer availableSeats) {
        this.availableSeats = availableSeats;
    }
}
