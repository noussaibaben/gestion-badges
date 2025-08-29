package com.ram.gestionbadges.metier;

import com.ram.gestionbadges.dao.entities.AccesAirport;
import com.ram.gestionbadges.dao.repositories.AccesAirportRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccesAirportService {
    private final AccesAirportRepository accesAirportRepository;

    public AccesAirportService(AccesAirportRepository accesAirportRepository) {
        this.accesAirportRepository = accesAirportRepository;
    }

    public List<AccesAirport> getAllAcces() {
        return accesAirportRepository.findAll();
    }

    public AccesAirport saveAcces(AccesAirport acces) {
        return accesAirportRepository.save(acces);
    }

    public void deleteAcces(Long id) {
        accesAirportRepository.deleteById(id);
    }
}
