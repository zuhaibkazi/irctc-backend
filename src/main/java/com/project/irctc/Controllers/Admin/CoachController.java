package com.project.irctc.Controllers.Admin;


import com.project.irctc.DTO.CoachDTO;
import com.project.irctc.Repos.CoachRepo;
import com.project.irctc.Service.Implementations.CoachService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/train-coach")
public class CoachController {
    @Autowired
    private CoachRepo coachRepo;

    @Autowired
    private CoachService coachService;

    @PostMapping("/create")
    public ResponseEntity<?> createCoach(
            @RequestBody CoachDTO coachDTO
            ){
        coachService.createCoach(coachDTO);
        return new ResponseEntity<>( HttpStatus.CREATED);
    }

    @PostMapping("/update/{trainScheduleId}")
    public ResponseEntity<?> updateCoach(
            @RequestBody CoachDTO coachDTO,
            @PathVariable Long trainScheduleId

    ){
        CoachDTO updatedCoach = coachService.updateCoach(trainScheduleId, coachDTO);
        return new ResponseEntity<>( updatedCoach,HttpStatus.OK);
    }

    @GetMapping("/all/{trainScheduleId}")
    public ResponseEntity<List<CoachDTO>> getAllCoachesByTrainScheduleId(
            @PathVariable Long trainScheduleId
    ){
        return new ResponseEntity<>(coachService.getAllCoaches(trainScheduleId),HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCoach(@PathVariable Long trainScheduleId
    )
    {
        coachService.deleteCoach(trainScheduleId);
        return new ResponseEntity<>(HttpStatus.OK);
    }


}
