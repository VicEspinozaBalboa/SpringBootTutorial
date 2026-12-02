package com.tutorial.car_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tutorial.car_service.entity.Car;
import com.tutorial.car_service.service.CarService;

@RestController 
@RequestMapping("/car")
public class CarController {
  @Autowired
    CarService carService;

    @GetMapping 
    public ResponseEntity<List<Car>> getAllCars() {
        List<Car> cars = carService.getAllCars();
        if (cars.isEmpty()) {
            return ResponseEntity.noContent().build();
        }   
        return ResponseEntity.ok(cars);
    }   

    @GetMapping ("/{id}")
    public ResponseEntity<Car> getCarById(@PathVariable("id") Integer id) {
        Car car = carService.getCarById(id);
        if (car == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(car);
    }   

    @PostMapping
    public ResponseEntity<Car> saveCar(@RequestBody Car car) {
        Car savedCar = carService.saveCar(car);
        return ResponseEntity.ok(savedCar);
    }   

    @GetMapping ("/byuser/{userId}")
    public ResponseEntity<List<Car>> getCarsByUserId(@PathVariable("userId") Integer userId) {
        List<Car> cars = carService.findByUserId(userId);
        return ResponseEntity.ok(cars);
    }

}
