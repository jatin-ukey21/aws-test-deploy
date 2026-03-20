package com.example.SpringBusBookingSystem.repository;

import com.example.SpringBusBookingSystem.entity.Booking;
import com.example.SpringBusBookingSystem.entity.Passenger;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PassengerRepository extends JpaRepository<Passenger, Long> {
    void removeAllByBooking(Booking booking);
}