package com.example.SpringBusBookingSystem.entity;

import com.example.SpringBusBookingSystem.entity.enums.BookingStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Entity
@Table(name = "bookings")
@Data
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "booking date must be specified")
    @Column(nullable = false)
    private LocalDate booking_date;

    @Column(nullable = false)
    private Double totalFare;

    @NotNull(message = "arrival time must be specified")
    @Column(nullable = false)
    @JsonFormat(pattern = "HH:mm")
    private LocalTime arrivalTime;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private BookingStatus status;

    //write validations, mappings

    @ManyToOne
    @JoinColumn(name = "bus_id")
    private Bus bus;

    @OneToMany(mappedBy = "booking", cascade = CascadeType.ALL,orphanRemoval = true)
    private List<Passenger> passengers;

    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonIgnore
    private User user;
}
