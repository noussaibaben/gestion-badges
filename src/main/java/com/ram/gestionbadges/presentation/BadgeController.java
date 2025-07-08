package com.ram.gestionbadges.presentation;

import com.ram.gestionbadges.dao.dto.BadgeDTO;
import com.ram.gestionbadges.dao.entities.Airport;
import com.ram.gestionbadges.dao.entities.Badge;
import com.ram.gestionbadges.dao.repositories.AirportRepository;
import com.ram.gestionbadges.dao.repositories.BadgeRepository;
import com.ram.gestionbadges.metier.BadgeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/badges")
public class BadgeController {

    @Autowired
    private BadgeService badgeService;

    @Autowired
    private BadgeRepository badgeRepository;

    @Autowired
    private AirportRepository airportRepository;

    @GetMapping
    public List<Badge> getAllBadges() {
        return badgeService.getAllBadges();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Badge> getBadgeById(@PathVariable Long id) {
        return badgeService.getBadgeById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Badge> createBadge(@RequestBody BadgeDTO badgeDTO) {
        Badge badge = new Badge();
        badge.setBadgeNumber(badgeDTO.getBadgeNumber());
        badge.setType(badgeDTO.getType());
        badge.setIssuedDate(badgeDTO.getIssuedDate());
        badge.setExpiryDate(badgeDTO.getExpiryDate());

        if (badgeDTO.getAirportId() != null) {
            Airport airport = airportRepository.findById(badgeDTO.getAirportId())
                    .orElseThrow(() -> new RuntimeException("Aéroport non trouvé avec l'ID : " + badgeDTO.getAirportId()));
            badge.setAirport(airport);
        }

        Badge saved = badgeRepository.save(badge);
        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBadge(@PathVariable Long id) {
        badgeService.deleteBadge(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{badgeId}/assign/{employeeId}")
    public ResponseEntity<Badge> assignBadgeToEmployee(
            @PathVariable Long badgeId,
            @PathVariable Long employeeId) {
        try {
            Badge badge = badgeService.assignBadgeToEmployee(badgeId, employeeId);
            return ResponseEntity.ok(badge);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
