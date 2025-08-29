package com.ram.gestionbadges.dao.repositories;

import com.ram.gestionbadges.dao.entities.Airport;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AirportRepository extends JpaRepository<Airport, Long> {
    Airport findByNomIgnoreCase(String name);
}
