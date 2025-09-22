package com.project.irctc.Controllers.Admin;

import com.project.irctc.DTO.TrainScheduleDTO;
import com.project.irctc.Service.Implementations.TrainScheduleServiceImplementation;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/train-schedule")
public class TrainSchdeuleController {

    @Autowired
    TrainScheduleServiceImplementation trainScheduleServiceImplementation;

    @Autowired
    ModelMapper modelMapper;

    @PostMapping("/create")
   public ResponseEntity<TrainScheduleDTO> create(
          @Valid @RequestBody TrainScheduleDTO trainScheduleDTO
    )
    {
        TrainScheduleDTO trainSchedule = trainScheduleServiceImplementation.createTrainSchedule(trainScheduleDTO);
        return ResponseEntity.ok(trainSchedule);
    }

    @GetMapping("/all/{id}")
   public ResponseEntity<List<TrainScheduleDTO>> getAll(@PathVariable int id){

        return new ResponseEntity<>(trainScheduleServiceImplementation.getAllSchedule(id), HttpStatus.OK);

    }

    @PutMapping("/update")
  public   ResponseEntity<TrainScheduleDTO> updateTrainSchedule(
      @Valid      @RequestBody TrainScheduleDTO trainScheduleDTO
    ) {
        return new ResponseEntity<>(trainScheduleServiceImplementation.updateSchedule(trainScheduleDTO),HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteSchedule(
            @PathVariable Long id
    ){
        trainScheduleServiceImplementation.deleteSchedule(id);
    }


}
