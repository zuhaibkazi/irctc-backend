package com.project.irctc.Controllers.Admin;

import com.project.irctc.Config.AppConstants;
import com.project.irctc.DTO.PagedResponse;
import com.project.irctc.DTO.StationDTO;
import com.project.irctc.Service.Implementations.StationServiceImplementation;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/stations")
public class StationController {
    @Autowired
    private StationServiceImplementation stationServiceImplementation;

    @PostMapping
    public ResponseEntity<StationDTO> createStation(
           @Valid @RequestBody StationDTO stationDTO
    ){
        StationDTO createdStation = stationServiceImplementation.create(stationDTO);
        return new ResponseEntity<>(createdStation, HttpStatus.CREATED);
    }

    @GetMapping
    public PagedResponse<StationDTO> viewStations(
            @RequestParam(value = "size",defaultValue = AppConstants.DEFAULT_PAGE_SIZE) int size,
            @RequestParam(value = "page",defaultValue = AppConstants.DEFAULT_PAGE_NO) int page,
            @RequestParam(value = "sortBy",defaultValue = "id") String sortBy,
            @RequestParam(value = "sortDir",defaultValue = "asc") String sortDir
    ){

        return stationServiceImplementation.viewStations(size, page, sortBy, sortDir);

    }

    @GetMapping("/{id}")
    public ResponseEntity<StationDTO> getStationsById(
            @PathVariable Long id
    ){
        StationDTO stationDTO=stationServiceImplementation.findStationById(id);
        return new ResponseEntity<>(stationDTO,HttpStatus.OK);
    }

    @PostMapping("/update/{id}")
    public ResponseEntity<StationDTO> updateStation(
            @Valid @PathVariable Long id,
            @Valid @RequestBody StationDTO stationDTO
    ){
        StationDTO updatedStationDTO = stationServiceImplementation.update(stationDTO, id);
        return new ResponseEntity<>(updatedStationDTO,HttpStatus.OK);
    }

    public ResponseEntity<Void> deleteStation(@Valid @PathVariable Long id){
        stationServiceImplementation.delete(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

}
