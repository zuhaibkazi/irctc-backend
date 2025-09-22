package com.project.irctc.Service;

import com.project.irctc.DTO.PagedResponse;
import com.project.irctc.DTO.StationDTO;
import com.project.irctc.DTO.TrainDTO;

public interface TrainService {

    void create(TrainDTO stationDTO);

    PagedResponse<TrainDTO> getAll(int size, int page, String sortBy, String sortDir);

}