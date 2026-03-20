package com.example.SpringBusBookingSystem.service;

import com.example.SpringBusBookingSystem.entity.Bus;
import com.example.SpringBusBookingSystem.exceptions.InvalidException;
import com.example.SpringBusBookingSystem.exceptions.ResourceNotFoundException;
import com.example.SpringBusBookingSystem.repository.BusRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class BusService {
    @Autowired
    private BusRepository busRepository;

    public String createBus(Bus bus){
        Bus savedBus = busRepository.save(bus);

        return "Bus with id: " + savedBus.getId() + " created successfully";
    }

    public List<Bus> getAllBuses(){
        return busRepository.findAll();
    }

    public Bus getBusById(Long id) {
        return busRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bus not found with id: " + id));
    }

    public Bus getBusByBusNumber(String busNumber){

        return busRepository.findByBusNumber(busNumber).orElseThrow(() ->
                new ResourceNotFoundException("Bus not found with bus number: " + busNumber));
    }

    public String deleteBus(String busNumber){
        busRepository.deleteByBusNumber(busNumber);

        return "Bus with bus number: " + busNumber + " deleted successfully";
    }

    public List<Bus> getBusesBySourceAndDestination(String source,String destination){
        return busRepository.findBySourceAndDestination(source,destination);
    }

    public String updateBus(Long id, Bus updatedBus){

        Bus bus = busRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bus not found"));

        bus.setSource(updatedBus.getSource());
        bus.setDestination(updatedBus.getDestination());
        bus.setFare(updatedBus.getFare());

        //condition for booked seats
        if (updatedBus.getTotalSeats() >= bus.getTotalSeats() - bus.getAvailableSeats()) {
            bus.setTotalSeats(updatedBus.getTotalSeats());
        } else {
            throw new InvalidException("Total seats cannot be less than booked seats");
        }

        return "Bus updated successfully";
    }

    @Transactional
    public String updateBusPartial(Long id, Map<String, Object> updates){

        Bus bus = busRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bus not found"));

        updates.forEach((key, value) -> {

            switch (key) {

                case "source":
                    bus.setSource((String) value);
                    break;

                case "destination":
                    bus.setDestination((String) value);
                    break;

                case "fare":
                    bus.setFare(Double.valueOf(value.toString()));
                    break;

                case "vehicleNumber":
                    bus.setVehicleNumber((String) value);
                    break;

                case "totalSeats":
                    int newTotalSeats = Integer.parseInt(value.toString());

                    int bookedSeats = bus.getTotalSeats() - bus.getAvailableSeats();

                    if (newTotalSeats < bookedSeats) {
                        throw new InvalidException("Total seats cannot be less than booked seats");
                    }

                    int extraSeats = newTotalSeats - bus.getTotalSeats();

                    bus.setTotalSeats(newTotalSeats);
                    bus.setAvailableSeats(bus.getAvailableSeats() + extraSeats);
                    break;

                default:
                    throw new InvalidException("Invalid field: " + key);
            }
        });

        return "Bus partially updated successfully";
    }
}
