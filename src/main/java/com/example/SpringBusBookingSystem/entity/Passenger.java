package com.example.SpringBusBookingSystem.entity;

import com.example.SpringBusBookingSystem.entity.enums.Gender;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import org.hibernate.validator.constraints.Range;

@Entity
@Table(name = "passengers")
@Data
public class Passenger {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "name cannot be empty")
    @Column(nullable = false)
    private String name;

    @NotNull(message = "age must be defined")
    @Column(nullable = false)
    private Integer age;

    @NotNull(message = "gender must be defined")
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Gender gender;

    @NotNull(message = "phone number must be defined")
//    @Range(min = 10,max = 10,message = "phone number should be of 10 digits")
    @Pattern(regexp = "\\d{10}", message = "phone number should be of 10 digits")
    @Column(nullable = false)
    private String phoneNo;

    @NotNull(message = "email cannot be null")
    @Email
    @Column(nullable = false,unique = true)
    private String email;

    @ManyToOne
    @JoinColumn(name = "booking_id")
    @JsonIgnore
    private Booking booking;
}
