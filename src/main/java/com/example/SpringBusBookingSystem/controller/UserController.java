package com.example.SpringBusBookingSystem.controller;

import com.example.SpringBusBookingSystem.entity.Booking;
import com.example.SpringBusBookingSystem.entity.Bus;
import com.example.SpringBusBookingSystem.entity.User;
import com.example.SpringBusBookingSystem.service.BookingService;
import com.example.SpringBusBookingSystem.service.BusService;
import com.example.SpringBusBookingSystem.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private BusService busService;

    @Autowired
    private BookingService bookingService;

    @Autowired
    private UserService userService;

    @GetMapping("/profile")
    public User getLoggedInUser(){
        return userService.getProfile();
    }

    @PatchMapping("/profile")
    public String updateProfile(@RequestBody Map<String, Object> updates){
        return userService.updateProfile(updates);
    }

    @GetMapping("/buses/search")
    public List<Bus> getBusBySourceAndDestination(@RequestParam String source, @RequestParam String destination){
        return busService.getBusesBySourceAndDestination(source,destination);
    }

    @GetMapping("/buses/{busId}")
    public Bus getBusDetail(@PathVariable Long busId){
        return busService.getBusById(busId);
    }

    @PostMapping("/create-booking")
    public String createBooking(@RequestBody @Valid Booking booking){
        return bookingService.createBooking(booking);
    }

    @GetMapping("/getUserBookings")
    public List<Booking> getUserBookings(){
        return bookingService.getAllBookingsOfCurrentUser();
    }

    @GetMapping("/getBookingDetail/{bookingId}")
    public Booking getParticularBookingDetail(@PathVariable Long bookingId){
        return bookingService.getBookingById(bookingId);
    }

    @PutMapping("/cancel-booking/{bookingId}")
    public String cancelBookingById(@PathVariable Long bookingId){
        return bookingService.cancelBooking(bookingId);
    }

    @PutMapping("/change-password")
    public String changePassword(@RequestParam String password){
        return userService.changePassword(password);
    }

    @PutMapping("/cancel-passenger-booking/{bid}/{pid}")
    public String cancelPassengerBooking(@PathVariable Long bid,@PathVariable Long pid){
        return bookingService.cancelBookingOfPassenger(bid, pid);
    }

}
