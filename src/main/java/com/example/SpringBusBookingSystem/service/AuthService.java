package com.example.SpringBusBookingSystem.service;

import com.example.SpringBusBookingSystem.entity.User;
import com.example.SpringBusBookingSystem.exceptions.InvalidException;
import com.example.SpringBusBookingSystem.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserRepository userRepository;

    //Note: Spring security handles POST /login
    /*
    * Login Request
        ↓
      UsernamePasswordAuthenticationFilter
        ↓
      AuthenticationManager
        ↓
      AuthenticationProvider
        ↓
      UserDetailsService (your method)
        ↓
      Authentication Object created
        ↓
      Stored in SecurityContext
    * */

    public String registerUser(User user){

        if (userRepository.findByUsername(user.getUsername()).isPresent()){
            throw new InvalidException("User already exists");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword())); //encoding the password
        User savedUser = userRepository.save(user);

        return "User created with id: " + savedUser.getId();
    }
}
