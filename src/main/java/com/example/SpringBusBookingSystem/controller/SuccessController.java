package com.example.SpringBusBookingSystem.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SuccessController {
    @GetMapping("/sucess")
    public String home(){
        return "Login successful";
    }
}
