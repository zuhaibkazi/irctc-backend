package com.project.irctc.Repos;

import com.project.irctc.DTO.CoachDTO;
import com.project.irctc.DTO.TrainScheduleDTO;
import com.project.irctc.Entity.Coach;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CoachRepo extends JpaRepository<Coach,Long> {

    @Query("Select c From Coach c where c.trainSchedule.id = ?1")
    public List<Coach> findByTrainScheduleId(Long id);


}
