package com.kongruksiam.crudapi.services;

import com.kongruksiam.crudapi.entity.plant.Plant;

import java.util.List;

public interface PlantService {
    Plant save(Plant plant);
    List<Plant> findAll();
    Plant findById(Integer id);
    void deleteById(Integer id);
}
