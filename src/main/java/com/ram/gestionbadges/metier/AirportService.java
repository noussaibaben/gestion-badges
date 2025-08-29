package com.ram.gestionbadges.metier;

import com.ram.gestionbadges.dao.entities.Airport;
import com.ram.gestionbadges.dao.entities.Pays;
import com.ram.gestionbadges.dao.repositories.AirportRepository;
import com.ram.gestionbadges.dao.repositories.PaysRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AirportService {

    @Autowired
    private AirportRepository airportRepository;

    @Autowired
    private PaysRepository paysRepository;

    public List<Airport> getAllAirports() {
        return airportRepository.findAll();
    }

    public Airport createAirport(Airport airport) {
        System.out.println("=== DEBUG AIRPORT SERVICE ===");
        System.out.println("Airport reçu: " + airport);
        System.out.println("Pays dans airport: " + airport.getPays());

        // Récupérer le pays complet depuis la base de données
        if (airport.getPays() != null && airport.getPays().getId() != null) {
            Long paysId = airport.getPays().getId();
            System.out.println("Recherche du pays avec ID: " + paysId);

            Optional<Pays> paysOptional = paysRepository.findById(paysId);
            System.out.println("Pays trouvé: " + paysOptional.isPresent());

            if (paysOptional.isPresent()) {
                Pays paysComplet = paysOptional.get();
                System.out.println("Pays complet récupéré: " + paysComplet);
                airport.setPays(paysComplet);
                System.out.println("Pays assigné à l'aéroport: " + airport.getPays());
            } else {
                System.err.println("ERREUR: Pays avec ID " + paysId + " non trouvé");
                throw new RuntimeException("Pays avec ID " + paysId + " non trouvé");
            }
        } else {
            System.err.println("ERREUR: Pays null ou ID null");
        }

        Airport savedAirport = airportRepository.save(airport);
        System.out.println("Airport sauvegardé: " + savedAirport);
        System.out.println("Pays dans airport sauvegardé: " + savedAirport.getPays());
        System.out.println("=== FIN DEBUG ===");

        return savedAirport;
    }

    public Optional<Airport> getAirportById(Long id) {
        return airportRepository.findById(id);
    }

    public Airport updateAirport(Airport airport) {
        // Même logique pour la mise à jour
        if (airport.getPays() != null && airport.getPays().getId() != null) {
            Optional<Pays> paysOptional = paysRepository.findById(airport.getPays().getId());
            if (paysOptional.isPresent()) {
                airport.setPays(paysOptional.get());
            } else {
                throw new RuntimeException("Pays avec ID " + airport.getPays().getId() + " non trouvé");
            }
        }
        return airportRepository.save(airport);
    }

    public void deleteAirport(Long id) {
        airportRepository.deleteById(id);
    }
}