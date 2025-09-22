package com.project.irctc.Service.Implementations;

import com.project.irctc.DTO.TrainRouteDTO;
import com.project.irctc.DTO.TrainStoppageResponse;
import com.project.irctc.Entity.Station;
import com.project.irctc.Entity.Train;
import com.project.irctc.Entity.TrainRoute;
import com.project.irctc.Exceptions.ResourceNotFound;
import com.project.irctc.Repos.StationRepo;
import com.project.irctc.Repos.TrainRepo;
import com.project.irctc.Repos.TrainRouteRepo;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class TrainRouteServiceImplementation {

    @Autowired
    TrainRouteRepo trainRouteRepo;
    @Autowired
    TrainRepo trainRepo;
    @Autowired
    StationRepo stationRepo;
    @Autowired
    ModelMapper modelMapper;

        public TrainRouteDTO create(TrainRouteDTO trainRouteDTO){

        Train train = trainRepo.findById(trainRouteDTO.getTrain().getTrainNumber()).orElseThrow(() -> new ResourceNotFound("train with the id not found"));
        Station station = stationRepo.findById(trainRouteDTO.getStation().getId()).orElseThrow(() -> new ResourceNotFound("station not found"));

        TrainRoute trainRoute = modelMapper.map(trainRouteDTO, TrainRoute.class);
        trainRoute.setTrain(train);
        trainRoute.setStation(station);
        return modelMapper.map(trainRouteRepo.save(trainRoute), TrainRouteDTO.class);
    }

 public  List<TrainStoppageResponse> getTrainStoppageDTO(int id){

        Train train = trainRepo.findById(id).orElseThrow(()->new ResourceNotFound("train not fond with given id"));
        List<TrainRoute> trainRoutes = trainRouteRepo.findByTrainId(id);
     List<TrainStoppageResponse> trainStoppageResponse = trainRoutes.stream().map((trainRoute -> modelMapper.map(trainRoute, TrainRouteDTO.class))).map(TrainStoppageResponse::from).toList();
return trainStoppageResponse;
 }

   public TrainRouteDTO updateTrainStoppage(TrainRouteDTO trainRouteDTO, Long id){
        TrainRoute trainRoute = trainRouteRepo.findById(id).orElseThrow(() -> new ResourceNotFound("no stoppage for given id"));
        Train train = trainRepo.findById(trainRouteDTO.getTrain().getTrainNumber()).orElseThrow(() -> new ResourceNotFound("train with the id not found"));
        Station station = stationRepo.findById(trainRouteDTO.getStation().getId()).orElseThrow(() -> new ResourceNotFound("station not found"));
        trainRoute.setTrain(train);
        trainRoute.setStation(station);
        trainRoute.setArrivalTime(trainRouteDTO.getArrivalTime());
        trainRoute.setDepartureTime(trainRouteDTO.getDepartureTime());
        trainRoute.setHaltMinutes(trainRouteDTO.getHaltMinutes());
        trainRoute.setStationOrder(trainRouteDTO.getStationOrder());
        trainRoute.setDistanceFromSource(trainRouteDTO.getDistanceFromSource());
        return modelMapper.map(trainRouteRepo.save(trainRoute), TrainRouteDTO.class);
    }


    public void deleteTrainStoppage(Long id){
        TrainRoute trainRoute = trainRouteRepo.findById(id).orElseThrow(() -> new ResourceNotFound("no stoppage for given id"));
        trainRouteRepo.deleteById(id);

    }



}
