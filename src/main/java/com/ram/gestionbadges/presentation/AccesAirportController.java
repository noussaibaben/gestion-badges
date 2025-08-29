package com.ram.gestionbadges.presentation;

import com.ram.gestionbadges.dao.entities.AccesAirport;
import com.ram.gestionbadges.metier.AccesAirportService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/acces")
@CrossOrigin(origins = "http://localhost:3000") // React
public class AccesAirportController {
    private final AccesAirportService accesAirportService;

    public AccesAirportController(AccesAirportService accesAirportService) {
        this.accesAirportService = accesAirportService;
    }

    @GetMapping
    public List<AccesAirport> getAllAcces() {
        return accesAirportService.getAllAcces();
    }

    @PostMapping
    public AccesAirport createAcces(@RequestBody AccesAirport acces) {
        return accesAirportService.saveAcces(acces);
    }

    @DeleteMapping("/{id}")
    public void deleteAcces(@PathVariable Long id) {
        accesAirportService.deleteAcces(id);
    }
}
