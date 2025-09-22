package com.project.irctc.Service.Implementations;

import com.project.irctc.DTO.TrainScheduleDTO;
import com.project.irctc.Entity.Train;
import com.project.irctc.Entity.TrainSchedule;
import com.project.irctc.Exceptions.ResourceNotFound;
import com.project.irctc.Repos.TrainRepo;
import com.project.irctc.Repos.TrainScheduleRepo;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainScheduleServiceImplementation
{
    @Autowired
    private TrainScheduleRepo trainScheduleRepo;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private TrainRepo trainRepo;

    public TrainScheduleDTO createTrainSchedule(TrainScheduleDTO trainScheduleDTO){
        System.out.println("looking for train with train Number " + trainScheduleDTO.getTrainNumber());
        Train train = trainRepo.findById(trainScheduleDTO.getTrainNumber()).orElseThrow(() -> new ResourceNotFound("no train of id found" + trainScheduleDTO.getTrainNumber()));
        TrainSchedule trainSchedule = modelMapper.map(trainScheduleDTO, TrainSchedule.class);
        trainSchedule.setTrain(train);
        TrainSchedule savedSchedule = trainScheduleRepo.save(trainSchedule);
        return modelMapper.map(savedSchedule,TrainScheduleDTO.class);
    }

    public List<TrainScheduleDTO> getAllSchedule(int id){

        Train train = trainRepo.findById(id).orElseThrow(() -> new ResourceNotFound("no train of id found"));
        List<TrainScheduleDTO> trainScheduleDTOS = trainScheduleRepo.findByTrainId(id).stream().map((trainSchedule) -> modelMapper.map(trainSchedule, TrainScheduleDTO.class)).toList();
        return trainScheduleDTOS;
    }

    public TrainScheduleDTO updateSchedule(TrainScheduleDTO trainScheduleDTO){

        TrainSchedule trainSchedule = trainScheduleRepo.findById(trainScheduleDTO.getId()).orElseThrow(() -> new ResourceNotFound("no such schedule exists"));
        trainSchedule.setRunDate(trainScheduleDTO.getRunDate());
        trainSchedule.setAvailableSeats(trainScheduleDTO.getAvailableSeats());
        trainScheduleRepo.save(trainSchedule);
        return trainScheduleDTO;
    }

    public void deleteSchedule(Long id){
        TrainSchedule trainSchedule = trainScheduleRepo.findById(id).orElseThrow(() -> new ResourceNotFound("no such schedule exists"));
        trainScheduleRepo.deleteById(id);
    }

}
