package com.project.irctc.Service;

import com.project.irctc.DTO.PagedResponse;
import com.project.irctc.DTO.StationDTO;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

public interface StationService {

    StationDTO create(StationDTO stationDTO);

    PagedResponse<StationDTO> viewStations(int size, int page, String sortBy, String sortDir);

}