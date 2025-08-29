package com.ram.gestionbadges.security;

import com.ram.gestionbadges.dao.entities.Role;
import com.ram.gestionbadges.dao.entities.User;
import com.ram.gestionbadges.dao.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initUsers(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.findByEmail("assia@gmail.com") == null) {
                User employe = new User();
                employe.setEmail("assia@gmail.com");
                employe.setPassword(passwordEncoder.encode("password"));
                employe.setRole(Role.EMPLOYEE);
                employe.setNom("assia");
                employe.setPrenom("Ben");
                userRepository.save(employe);
            }

            if (userRepository.findByEmail("admin@gmail.com") == null) {
                User admin = new User();
                admin.setEmail("admin@gmail.com");
                admin.setPassword(passwordEncoder.encode("passwordAdmin"));
                admin.setRole(Role.ADMIN);
                admin.setNom("Admin");
                admin.setPrenom("Super");
                userRepository.save(admin);
            }
        };
    }


}
