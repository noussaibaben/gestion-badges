package com.ram.gestionbadges.dao.repositories;

import com.ram.gestionbadges.dao.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByName(String name);
}
