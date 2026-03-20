package com.example.SpringBusBookingSystem.controller;

import com.example.SpringBusBookingSystem.entity.User;
import com.example.SpringBusBookingSystem.service.AuthService;
import com.example.SpringBusBookingSystem.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/registerUser")
    public String registerUser(@RequestBody @Valid User user){
        return authService.registerUser(user);
    }


}
