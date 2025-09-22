package com.project.irctc.Entity;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
public class Coach {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "train_schedule_id")
    private TrainSchedule trainSchedule;

    @Enumerated(EnumType.STRING)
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

    public TrainSchedule getTrainSchedule() {
        return trainSchedule;
    }

    public void setTrainSchedule(TrainSchedule trainSchedule) {
        this.trainSchedule = trainSchedule;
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

    public boolean isSeatAvailable(int seatToBook){
        return availableSeats>=seatToBook;
    }




}
