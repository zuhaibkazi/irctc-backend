package com.project.irctc.Repos;

import com.project.irctc.Entity.TrainRoute;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TrainRouteRepo extends JpaRepository<TrainRoute,Long> {


    @Query("SELECT tr FROM TrainStoppage tr WHERE tr.train.trainNumber=?1 order by tr.stationOrder")
    public List<TrainRoute> findByTrainId(int id);


}
