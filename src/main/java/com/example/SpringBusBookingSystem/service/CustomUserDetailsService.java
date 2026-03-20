package com.example.SpringBusBookingSystem.service;

import com.example.SpringBusBookingSystem.entity.User;
import com.example.SpringBusBookingSystem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;

    //Notes
    /*
    * Spring Security internally does:
    1. Takes username from login form
    2. Calls loadUserByUsername(username)
    3. Gets user from DB
    4. Compares password using PasswordEncoder
    *
    * username not found or password wrong exceptions are handled by Spring Security itself
    * */


    @Override
    public UserDetails loadUserByUsername(String username) {
        //METHOD 1
//        User user = userRepository.findByUsername(username)
//                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
//
//        return org.springframework.security.core.userdetails.User
//                .withUsername(user.getUsername())
//                .password(user.getPassword()) //encoded
//                .roles(user.getRoleType().name())
//                .build();

        //METHOD 2 - Custom user details service
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }
}
