package com.project.irctc.Entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;


@Entity
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})

public class Train {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int trainNumber;
    @NotEmpty
    private String name;
    private int coaches;
    @OneToOne(cascade=CascadeType.ALL)
    private TrainImage trainImage;
    @ManyToOne
    @JoinColumn(name = "source_station_id")
    private Station sourceStation;
    @ManyToOne
    @JoinColumn(name = "destination_column_id")
    private Station destinationStation;

    @OneToMany(mappedBy = "train")
    private List<TrainRoute> trainRoutes;

    @OneToMany(mappedBy = "train")
    private List<TrainSchedule> trainSchedule;

    private Long totalDistance;
    public Station getSourceStation() {
        return sourceStation;
    }

    public void setSourceStation(Station sourceStation) {
        this.sourceStation = sourceStation;
    }

    public Station getDestinationStation() {
        return destinationStation;
    }

    public void setDestinationStation(Station destinationStation) {
        this.destinationStation = destinationStation;
    }

    public List<TrainRoute> getTrainRoutes() {
        return trainRoutes;
    }

    public void setTrainRoutes(List<TrainRoute> trainRoutes) {
        this.trainRoutes = trainRoutes;
    }

    public List<TrainSchedule> getTrainSchedule() {
        return trainSchedule;
    }

    public void setTrainSchedule(List<TrainSchedule> trainSchedule) {
        this.trainSchedule = trainSchedule;
    }

    public TrainImage getTrainImage() {
        return trainImage;
    }

    public void setTrainImage(TrainImage trainImage) {
        this.trainImage = trainImage;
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
