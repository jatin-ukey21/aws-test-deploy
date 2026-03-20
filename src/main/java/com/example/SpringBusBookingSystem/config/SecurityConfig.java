package com.example.SpringBusBookingSystem.config;

import com.example.SpringBusBookingSystem.service.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
/*
In short: **`@EnableWebSecurity` switches on Spring Security’s web security features and lets you customize them.**

- It registers the security filter chain that intercepts HTTP requests.
- It gives you a hook to define your own rules (like which URLs need authentication, login/logout behavior, CSRF settings, etc.).
- In Spring Boot, it’s **not mandatory** because Boot auto-configures security if you add the starter. You only use it when you want to override or fine‑tune the defaults.

So, think of it as: **“turn on web security and allow me to configure it.”**

* */
public class SecurityConfig {

    @Autowired
    private CustomUserDetailsService customUserDetailsService;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/auth/**").permitAll()
                        .requestMatchers("/sucess").permitAll()
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .requestMatchers("/user/**").hasRole("USER")
                        .anyRequest().authenticated()
                )
                .userDetailsService(customUserDetailsService)
                .formLogin(form -> form
                        .defaultSuccessUrl("/sucess", true)
                )
                .logout(Customizer.withDefaults());

        return http.build();
    }
}
