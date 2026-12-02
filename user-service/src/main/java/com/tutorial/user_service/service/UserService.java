package com.tutorial.user_service.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.tutorial.user_service.entity.User;
import com.tutorial.user_service.feignclients.BikeFeignClient;
import com.tutorial.user_service.feignclients.CarFeignClient;
import com.tutorial.user_service.model.Bike;
import com.tutorial.user_service.model.Car;
import com.tutorial.user_service.repository.UserRepository;

@Service 
public class UserService {
    @Autowired 
    UserRepository userRepository;
    @Autowired 
    RestTemplate restTemplate;
    @Autowired 
    CarFeignClient carFeignClient;
    @Autowired 
    BikeFeignClient bikeFeignClient;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    public User getUserById(Integer id) {
        return userRepository.findById(id).orElse(null);
    }

   public User saveUser(User user) {
        return userRepository.save(user);
    }
    
    public List<Car> getCars(Integer userId) {
        List<Car> cars = restTemplate.getForObject("http://localhost:8002/car/byuser/" + userId, List.class);
        return cars;
    }

    public List<Bike> getBikes(Integer userId) {
        List<Bike> bikes = restTemplate.getForObject("http://localhost:8003/bike/byuser/" + userId, List.class);
        return bikes;
    }

    public Car saveCar(Integer userId, Car car) {
        car.setUserId(userId);
        Car newCar = carFeignClient.saveCar(car);
        return newCar;   
    }

    public Bike saveBike(Integer userId, Bike bike) {
        bike.setUserId(userId);
        Bike newBike = bikeFeignClient.saveBike(bike);
        return newBike;   
    }

    public Map<String, Object> getUserAndVehicles(Integer userId) {
        Map<String, Object> result = new HashMap<>();
        User user = userRepository.findById(userId).orElse(null);
        if (user == null) {
            result.put("Message", "User not found");
            return result;
        }
        result.put("User", user);

        List<Car> cars = carFeignClient.getCarsByUserId(userId);
        if (cars.isEmpty()) {
            result.put("Cars", "User has no cars");
        } 
        else {
            result.put("Cars", cars);
        }

        List<Bike> bikes = bikeFeignClient.getBikesByUserId(userId);
        if (bikes.isEmpty()) {
            result.put("Bikes", "User has no bikes");
        } 
        else {
            result.put("Bikes", bikes);
        }
        return result;
    }   
}
