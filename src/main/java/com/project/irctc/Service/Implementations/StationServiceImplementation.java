package com.project.irctc.Service.Implementations;

import com.project.irctc.DTO.PagedResponse;
import com.project.irctc.Entity.Station;
import com.project.irctc.DTO.StationDTO;
import com.project.irctc.Exceptions.ResourceNotFound;
import com.project.irctc.Repos.StationRepo;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class StationServiceImplementation {
    @Autowired
    private StationRepo stationRepo;
    @Autowired
    private ModelMapper modelMapper;
    public StationDTO create(StationDTO stationDTO){

        Station station = modelMapper.map(stationDTO, Station.class);
        Station savedStation = stationRepo.save(station);
        return  modelMapper.map(savedStation,StationDTO.class);
    }

    public PagedResponse<StationDTO> viewStations(int size, int page, String sortBy, String sortDir){
        Sort sort= sortDir.trim().equalsIgnoreCase("asc")?Sort.by(sortBy).ascending():Sort.by(sortBy).descending();
        Pageable pageable= PageRequest.of(page,size,sort);
        Page<Station> stationPage = stationRepo.findAll(pageable);
        Page<StationDTO> stationDTOPage = stationPage.map(station -> modelMapper.map(station, StationDTO.class));
        return PagedResponse.fromPage(stationDTOPage);
    }

    public StationDTO findStationById(Long id) {
        System.out.println("finding by id......");
        Station station = stationRepo.findById(id).orElseThrow(() -> new ResourceNotFound("train with the id not exist"));
        return modelMapper.map(station,StationDTO.class);
    }

    public StationDTO update(StationDTO stationDTO,Long id) {
        Station station = stationRepo.findById(id).orElseThrow(() -> new ResourceNotFound("Id provided does not exist"));
        station.setState(stationDTO.getState());
        station.setCity(stationDTO.getCity());
        station.setName(stationDTO.getName());
        Station savedStation = stationRepo.save(station);
        return modelMapper.map(savedStation,StationDTO.class);
    }

    public void delete( Long id) {
        Station station = stationRepo.findById(id).orElseThrow(() -> new ResourceNotFound("Id provided does not exist"));
        stationRepo.deleteById(id);

    }
}

