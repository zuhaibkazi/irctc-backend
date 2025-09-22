package com.project.irctc.Controllers.Admin;

import com.project.irctc.DTO.TrainRouteDTO;
import com.project.irctc.DTO.TrainStoppageResponse;
import com.project.irctc.Service.Implementations.TrainRouteServiceImplementation;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/train-stoppage/admin")
public class TrainRouteControllerAdmin {

    @Autowired
    TrainRouteServiceImplementation trainRouteServiceImplementation;

    @PostMapping("/create")
   ResponseEntity<TrainRouteDTO> createTrainStoppage(
          @Valid @RequestBody TrainRouteDTO trainRouteDTO)
   {
       return new ResponseEntity<>(trainRouteServiceImplementation.create(trainRouteDTO), HttpStatus.CREATED);
   }

   @GetMapping("/all/{id}")
   ResponseEntity<List<TrainStoppageResponse>> getAllStoppages(
           @PathVariable int id
   ){
       System.out.println("in get all stoppages");
        return ResponseEntity.ok(trainRouteServiceImplementation.getTrainStoppageDTO(id));
   }



}
