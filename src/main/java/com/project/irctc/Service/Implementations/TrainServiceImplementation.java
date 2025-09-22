package com.project.irctc.Service.Implementations;

import com.project.irctc.DTO.PagedResponse;
import com.project.irctc.DTO.TrainDTO;
import com.project.irctc.Entity.Station;
import com.project.irctc.Entity.Train;
import com.project.irctc.Exceptions.ResourceNotFound;
import com.project.irctc.Repos.StationRepo;
import com.project.irctc.Repos.TrainRepo;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;

@Service
public class TrainServiceImplementation {
    @Autowired
   private TrainRepo trainRepo;
    @Autowired
   private ModelMapper modelMapper;

    @Autowired
    private StationRepo stationRepo;

    public PagedResponse<TrainDTO> getAll(int size,int page,String sortBy,String sortDir){

        //pehle sorting fir paging
        //sorting ke liye Sort class ka object banayege with the help of its static method
        Sort sort=  sortDir.trim().equalsIgnoreCase("asc")?Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page,size,sort);

        Page<Train> trainPage = trainRepo.findAll(pageable);

        Page<TrainDTO> trainPageDTO = trainPage.map(train -> modelMapper.map(train, TrainDTO.class));
        return PagedResponse.fromPage(trainPageDTO);
    }

    public TrainDTO getById(int id){
        Train train = trainRepo.findById(id).orElseThrow(() -> new ResourceNotFound("resource not found"));
        return modelMapper.map(train, TrainDTO.class);
    }

    public void deleteById(int id){
        Train train = trainRepo.findById(id).orElseThrow(() -> new ResourceNotFound("resource not found"));
        trainRepo.deleteById(id);
    }

    public void deleteAll(){
        trainRepo.deleteAll();
    }

    public void addTrain(TrainDTO trainDTO) {

        Station sourceStation = stationRepo.findById(trainDTO.getSourceStation().getId()).orElseThrow(() -> new ResourceNotFound("source station not found"));
        Station destinationStation = stationRepo.findById(trainDTO.getDestinationStation().getId()).orElseThrow(() -> new ResourceNotFound("destination not found"));

        Train train = modelMapper.map(trainDTO, Train.class);
        train.setSourceStation(sourceStation);
        train.setDestinationStation(destinationStation);
        Train savedTrain = trainRepo.save(train);
    }

    public TrainDTO updateTrain(TrainDTO trainDTO,int id){
        Train train = trainRepo.findById(id).orElseThrow(() -> new ResourceNotFound("resource not found"));
        train.setTrainNumber(trainDTO.getTrainNumber());
        train.setName(trainDTO.getName());
        train.setTotalDistance(trainDTO.getTotalDistance());
        Station sourceStation = stationRepo.findById(trainDTO.getSourceStation().getId()).orElseThrow(() -> new ResourceNotFound("source station not found"));
        Station destinationStation = stationRepo.findById(trainDTO.getDestinationStation().getId()).orElseThrow(() -> new ResourceNotFound("destination not found"));
        train.setSourceStation(sourceStation);
        train.setDestinationStation(destinationStation);
        Train savedTrain = trainRepo.save(train);
        return modelMapper.map(savedTrain, TrainDTO.class);
    }
}
