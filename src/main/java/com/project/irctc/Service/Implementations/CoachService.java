package com.project.irctc.Service.Implementations;


import com.project.irctc.DTO.CoachDTO;
import com.project.irctc.Entity.Coach;
import com.project.irctc.Entity.TrainSchedule;
import com.project.irctc.Exceptions.ResourceNotFound;
import com.project.irctc.Repos.CoachRepo;
import com.project.irctc.Repos.TrainScheduleRepo;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

@Service
public class CoachService {
    @Autowired
    private CoachRepo coachRepo;

    @Autowired
    private  TrainScheduleRepo trainScheduleRepo;

    @Autowired
    private ModelMapper modelMapper;


    public void createCoach(CoachDTO coachDTO){
        TrainSchedule trainSchedule = trainScheduleRepo.findById(coachDTO.getTrainScheduleId()).orElseThrow(() -> new ResourceNotFound("train schedule with id does not exist"));
        Coach coach = modelMapper.map(coachDTO, Coach.class);
        coach.setTrainSchedule(trainSchedule);
        coachRepo.save(coach);
    }

    public List<CoachDTO> getAllCoaches(Long trainScheduleId){

        TrainSchedule trainSchedule = trainScheduleRepo.findById(trainScheduleId).orElseThrow(() -> new ResourceNotFound("train schedule with id does not exist"));
        List<Coach> coaches = coachRepo.findByTrainScheduleId(trainScheduleId);
        List<CoachDTO> coachDTO = coaches.stream().map((coach) -> modelMapper.map(coach, CoachDTO.class)).toList();
        return coachDTO;
    }

    public CoachDTO updateCoach(Long trainScheduleId,CoachDTO coachDTO){

        TrainSchedule trainSchedule = trainScheduleRepo.findById(trainScheduleId).orElseThrow(() -> new ResourceNotFound("train schedule with id does not exist"));
        Coach coach = coachRepo.findById(coachDTO.getId()).orElseThrow(() -> new ResourceNotFound("coach does not exist"));
        coach.setCoachType(coachDTO.getCoachType());
        coach.setPrice(coachDTO.getPrice());
        coach.setAvailableSeats(coachDTO.getAvailableSeats());
        coach.setTotalSeats(coachDTO.getTotalSeats());
        coach.setTrainSchedule(trainSchedule);
        coach.setSeatNumberToAssign(coachDTO.getSeatNumberToAssign());
        coach.setCoachOrder(coachDTO.getCoachOrder());
        Coach savedCoach = coachRepo.save(coach);
        return modelMapper.map(savedCoach,CoachDTO.class);
    }

    public void deleteCoach(Long coachId){


        Coach coach = coachRepo.findById(coachId).orElseThrow(() -> new ResourceNotFound("coach does not exist!!"));

        coachRepo.delete(coach);

    }


    public List<Integer> bookSeat(int seatToBook,Long trainScheduleId,Long coachId){

        TrainSchedule trainSchedule = trainScheduleRepo.findById(trainScheduleId).orElseThrow(() -> new ResourceNotFound("train schedule with id does not exist"));
        Coach coach = coachRepo.findById(coachId).orElseThrow(() -> new ResourceNotFound("coach does not exist!!"));
     if(coach.isSeatAvailable(seatToBook))
     {
            coach.setAvailableSeats(coach.getAvailableSeats() - seatToBook);

            List<Integer> bookedSeats = new ArrayList<>();
            for (int i = 1; i < seatToBook; i++) {
                bookedSeats.add(coach.getSeatNumberToAssign());
                coach.setSeatNumberToAssign(coach.getSeatNumberToAssign() + 1);
            }
            return bookedSeats;
        }
        else throw new IllegalStateException("No seats available in this coach");


    }

}
