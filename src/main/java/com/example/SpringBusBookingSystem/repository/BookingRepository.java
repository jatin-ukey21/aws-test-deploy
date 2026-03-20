package com.example.SpringBusBookingSystem.repository;

import com.example.SpringBusBookingSystem.entity.Booking;
import com.example.SpringBusBookingSystem.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUser(User user);
}