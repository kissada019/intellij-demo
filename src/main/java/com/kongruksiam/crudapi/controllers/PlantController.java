package com.kongruksiam.crudapi.controllers;

import com.kongruksiam.crudapi.entity.plant.Plant;
import com.kongruksiam.crudapi.services.PlantService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PlantController {

    private PlantService plantService;

    public PlantController(PlantService plantService) {this.plantService = plantService;}

    @PostMapping("/plants")
    public Plant addPlant(@RequestBody Plant plant) {
        plant.setPlantId(0);
        return plantService.save(plant);
    }

    @GetMapping("/plants")
    public List<Plant> getAllPlant(){return plantService.findAll();}

    @GetMapping("/plants/{id}")
    public Plant getPlant(@PathVariable int id){return plantService.findById(id);}

    @PutMapping("/plants")
    public Plant updatePlant(@RequestBody Plant plant){return plantService.save(plant);}

    @DeleteMapping("/plants/{id}")
    public String deletePlant(@PathVariable int id){
        Plant myPlant = plantService.findById(id);
        if(myPlant == null){
            throw  new RuntimeException("ไม่พบข้อมูลต้นไม้"+id);
        }
        plantService.deleteById(id);
        return "ลบข้อมูลต้นไม้รหัส " + id + " เรัยบร้อยแล้ว";
    }
}
