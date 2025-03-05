package com.kongruksiam.crudapi.services;

import com.kongruksiam.crudapi.entity.plant.Plant;
import com.kongruksiam.crudapi.repository.PlantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlantServiceAction implements PlantService {

    private PlantRepository plantRepository;

    @Autowired
    public PlantServiceAction(PlantRepository plantRepository) {this.plantRepository = plantRepository;}

    @Override
    public Plant save(Plant plant) {
        return plantRepository.save(plant);
    }

    @Override
    public List<Plant> findAll() {
        return plantRepository.findAll();
    }

    @Override
    public Plant findById(Integer id) {
      Optional<Plant> result = plantRepository.findById(id);
      Plant data = null;
      if (result.isPresent()) {
          data = result.get();
      }else {
          throw  new RuntimeException("ไม่พบข้อมูลต้นไม้รหัส"+id);
      }
        return data;
    }

    @Override
    public void  deleteById(Integer id) {
        plantRepository.deleteById(id);
    }

}
