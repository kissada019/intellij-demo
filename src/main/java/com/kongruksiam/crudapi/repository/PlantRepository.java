package com.kongruksiam.crudapi.repository;

import com.kongruksiam.crudapi.entity.plant.Plant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlantRepository extends JpaRepository<Plant,Integer> {

}
