package com.project.irctc.DTO;

import com.project.irctc.Entity.CoachType;
import com.project.irctc.Entity.TrainSchedule;
import jakarta.persistence.*;

public class CoachDTO {


    private Long id;


    private Long trainScheduleId;


    private CoachType coachType;

    private Integer totalSeats;
    private Integer availableSeats;

    private Double price;

    private Integer seatNumberToAssign;

    private Integer coachOrder;

    public Integer getCoachOrder() {
        return coachOrder;
    }

    public void setCoachOrder(Integer coachOrder) {
        this.coachOrder = coachOrder;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getTrainScheduleId() {
        return trainScheduleId;
    }

    public void setTrainScheduleId(Long trainScheduleId) {
        this.trainScheduleId = trainScheduleId;
    }

    public CoachType getCoachType() {
        return coachType;
    }

    public void setCoachType(CoachType coachType) {
        this.coachType = coachType;
    }

    public Integer getTotalSeats() {
        return totalSeats;
    }

    public void setTotalSeats(Integer totalSeats) {
        this.totalSeats = totalSeats;
    }

    public Integer getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(Integer availableSeats) {
        this.availableSeats = availableSeats;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getSeatNumberToAssign() {
        return seatNumberToAssign;
    }

    public void setSeatNumberToAssign(Integer seatNumberToAssign) {
        this.seatNumberToAssign = seatNumberToAssign;
    }
}
