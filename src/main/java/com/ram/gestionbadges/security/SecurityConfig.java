package com.ram.gestionbadges.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.Customizer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/**").permitAll() // autoriser les requêtes vers /api/**
                        .anyRequest().authenticated()           // authentification requise pour les autres
                )
                .csrf(csrf -> csrf.disable())               // CSRF désactivé
                .httpBasic(Customizer.withDefaults());      // Authentification HTTP Basic

        return http.build();
    }
}
