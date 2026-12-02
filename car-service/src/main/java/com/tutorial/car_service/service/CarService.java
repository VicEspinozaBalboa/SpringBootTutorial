package com.tutorial.car_service.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tutorial.car_service.entity.Car;
import com.tutorial.car_service.repository.CarRepository;

@Service 
public class CarService {
 @Autowired 
    CarRepository carRepository;

    public List<Car> getAllCars() {
        return carRepository.findAll();
    }
    
    public Car getCarById(Integer id) {
        return carRepository.findById(id).orElse(null);
    }

   public Car saveCar(Car car) {
        return carRepository.save(car);
    }

    public List<Car> findByUserId(Integer userId) {
        return carRepository.findByUserId(userId);
    }   
}
