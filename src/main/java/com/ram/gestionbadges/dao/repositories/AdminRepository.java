package com.ram.gestionbadges.dao.repositories;

import com.ram.gestionbadges.dao.entities.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepository extends JpaRepository<Admin, Long> {
}
