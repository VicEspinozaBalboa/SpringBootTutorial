package com.tutorial.bike_service.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tutorial.bike_service.entity.Bike;
import com.tutorial.bike_service.repository.BikeRepository;

@Service 
public class BikeService {
 @Autowired 
    BikeRepository bikeRepository;

    public List<Bike> getAllBikes() {
        return bikeRepository.findAll();
    }
    
    public Bike getBikeById(Integer id) {
        return bikeRepository.findById(id).orElse(null);
    }

   public Bike saveBike(Bike bike) {
        return bikeRepository.save(bike);
    }

    public List<Bike> findByUserId(Integer userId) {
        return bikeRepository.findByUserId(userId);
    }   
}
