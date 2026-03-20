package com.example.SpringBusBookingSystem.controller;

import com.example.SpringBusBookingSystem.entity.Booking;
import com.example.SpringBusBookingSystem.entity.Bus;
import com.example.SpringBusBookingSystem.entity.Passenger;
import com.example.SpringBusBookingSystem.entity.User;
import com.example.SpringBusBookingSystem.service.BookingService;
import com.example.SpringBusBookingSystem.service.BusService;
import com.example.SpringBusBookingSystem.service.PassengerService;
import com.example.SpringBusBookingSystem.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("admin")
public class AdminController {

    @Autowired
    private BusService busService;

    @Autowired
    private BookingService bookingService;

    @Autowired
    private UserService userService;

    @Autowired
    private PassengerService passengerService;

    @PostMapping("/create-bus")
    public String createBus(@RequestBody @Valid Bus bus){
        return busService.createBus(bus);
    }

    @GetMapping("/getAllBuses")
    public List<Bus> getAllBuses(){
        return busService.getAllBuses();
    }

    @GetMapping("/getBusByBusNumber/{busNumber}")
    public Bus getBusByBusNumber(@PathVariable String busNumber){
        return busService.getBusByBusNumber(busNumber);
    }


    @GetMapping("/getAllBookings")
    public List<Booking> getAllBookings(){
        return bookingService.getAllBookings();
    }

    @GetMapping("/getAllUsers")
    public List<User> getAllUsers(){
        return userService.getAllUsers();
    }

    @GetMapping("/getAllPassengers")
    public List<Passenger> getAllPassengers(){
        return passengerService.getAllPassengers();
    }

    @PutMapping("/busesFullUpdate/{id}")
    public String updateBus(@PathVariable Long id, @RequestBody Bus bus){
        return busService.updateBus(id, bus);
    }

    @PatchMapping("/busesPartialUpdate/{id}")
    public String updateBusPartial(@PathVariable Long id,
                                   @RequestBody Map<String, Object> updates){
        return busService.updateBusPartial(id, updates);
    }

    @PutMapping("/cancel-passenger-booking/{bid}/{pid}")
    public String cancelPassengerBookingByAdmin(@PathVariable Long bid,@PathVariable Long pid){
        return bookingService.cancelBookingOfPassenger(bid, pid);
    }
}
