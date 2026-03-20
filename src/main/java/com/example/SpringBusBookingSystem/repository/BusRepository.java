package com.example.SpringBusBookingSystem.repository;

import com.example.SpringBusBookingSystem.entity.Bus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BusRepository extends JpaRepository<Bus, Long> {
    Optional<Bus> findByBusNumber(String busNumber);

    void deleteByBusNumber(String busNumber);

    List<Bus> findBySourceAndDestination(String source, String destination);
}