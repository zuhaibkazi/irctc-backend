package com.project.irctc.Repos;

import com.project.irctc.Entity.Station;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StationRepo extends JpaRepository<Station,Long> {
}
