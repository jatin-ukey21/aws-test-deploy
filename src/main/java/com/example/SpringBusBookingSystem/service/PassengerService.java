package com.example.SpringBusBookingSystem.service;

import com.example.SpringBusBookingSystem.entity.Passenger;
import com.example.SpringBusBookingSystem.repository.PassengerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PassengerService {

    @Autowired
    private PassengerRepository passengerRepository;

    public List<Passenger> getAllPassengers(){
        return passengerRepository.findAll();
    }
}
