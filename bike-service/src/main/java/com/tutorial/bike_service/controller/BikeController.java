package com.tutorial.bike_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tutorial.bike_service.entity.Bike;
import com.tutorial.bike_service.service.BikeService;

@RestController 
@RequestMapping("/bike")
public class BikeController {
  @Autowired
    BikeService bikeService;

    @GetMapping 
    public ResponseEntity<List<Bike>> getAllBikes() {
        List<Bike> bikes = bikeService.getAllBikes();
        if (bikes.isEmpty()) {
            return ResponseEntity.noContent().build();
        }   
        return ResponseEntity.ok(bikes);
    }   

    @GetMapping ("/{id}")
    public ResponseEntity<Bike> getBikeById(@PathVariable("id") Integer id) {
        Bike bike = bikeService.getBikeById(id);
        if (bike == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(bike);
    }   

    @PostMapping
    public ResponseEntity<Bike> saveBike(@RequestBody Bike bike) {
        Bike savedBike = bikeService.saveBike(bike);
        return ResponseEntity.ok(savedBike);
    }   

    @GetMapping ("/byuser/{userId}")
    public ResponseEntity<List<Bike>> getBikesByUserId(@PathVariable("userId") Integer userId) {
        List<Bike> bikes = bikeService.findByUserId(userId);
        return ResponseEntity.ok(bikes);
    }

}
