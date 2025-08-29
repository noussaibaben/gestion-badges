package com.ram.gestionbadges.dao.repositories;

import com.ram.gestionbadges.dao.entities.Company;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyRepository extends JpaRepository<Company, Long> {
    Company findByNomIgnoreCase(String nom);
}
