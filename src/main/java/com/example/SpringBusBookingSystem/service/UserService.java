package com.example.SpringBusBookingSystem.service;

import com.example.SpringBusBookingSystem.entity.User;
import com.example.SpringBusBookingSystem.entity.enums.RoleType;
import com.example.SpringBusBookingSystem.exceptions.InvalidException;
import com.example.SpringBusBookingSystem.exceptions.ResourceNotFoundException;
import com.example.SpringBusBookingSystem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public List<User> getAllUsers(){
        return userRepository.findByRoleType(RoleType.USER);
    }

    public User getUserById(Long userId){
        return userRepository.findById(userId).orElseThrow(
                () -> new ResourceNotFoundException("User not found")
        );
    }

    public User getUserByUsername(String username){
        return userRepository.findByUsername(username).orElseThrow(
                () -> new ResourceNotFoundException("User not found")
        );
    }

    @Transactional
    public String changePassword(String password) {
        //logged In user will change its password
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setPassword(passwordEncoder.encode(password));

        return "Password change successfully";
    }

    public User getLoggedInUser() {
        String username = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    public User getProfile(){
        return getLoggedInUser();
    }

    public String updateProfile(Map<String, Object> updates) {
        //Dummy logged-in user (for now)
        User user = getLoggedInUser();

        updates.forEach((key, value) -> {
            switch (key){
                case "name":
                    user.setName((String) value);
                    break;

                default:
                    throw new InvalidException("Invalid field: " + key);
            }
        });

        userRepository.save(user);

        return "Profile updated successfully";
    }
}
