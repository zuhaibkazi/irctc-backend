package com.project.irctc.Repos;

import com.project.irctc.Entity.TrainSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TrainScheduleRepo extends JpaRepository<TrainSchedule,Long> {


    @Query("SELECT tr FROM TrainSchedule tr where tr.train.trainNumber=?1 order by runDate")
    List<TrainSchedule> findByTrainId(int id);
}
