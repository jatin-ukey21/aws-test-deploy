package com.example.SpringBusBookingSystem.repository;

import com.example.SpringBusBookingSystem.entity.User;
import com.example.SpringBusBookingSystem.entity.enums.RoleType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);

    List<User> findByRoleType(RoleType roleType);
}