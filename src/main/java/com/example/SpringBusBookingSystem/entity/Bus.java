package com.example.SpringBusBookingSystem.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "buses")
@Data
public class Bus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Bus number cannot be empty")
    @Column(nullable = false,unique = true)
    private String busNumber;

    @NotNull(message = "vehicle number cannot be empty")
    @Column(nullable = false,unique = true)
    private String vehicleNumber;

    @NotNull(message = "source must be defined")
    @Column(nullable = false)
    private String source;

    @NotNull(message = "destination must be defined")
    @Column(nullable = false)
    private String destination;

    @NotNull(message = "total seats cannot be empty")
    @Min(value = 30,message = "totalSeats must be at least 30")
    @Column(nullable = false)
    private Integer totalSeats;

    @NotNull(message = "source must be defined")
    @Column(nullable = false)
    private Integer availableSeats;

    @NotNull(message = "fare must be set")
    @Min(value = 300,message = "bus minimum price must be 300")
    @Column(nullable = false)
    private Double fare;

    @OneToMany(mappedBy = "bus",cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Booking> bookings = new ArrayList<>();
}
