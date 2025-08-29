package com.ram.gestionbadges.presentation;

import com.ram.gestionbadges.dao.dto.BadgeDTO;
import com.ram.gestionbadges.dao.entities.Badge;
import com.ram.gestionbadges.dao.entities.User;
import com.ram.gestionbadges.dao.repositories.UserRepository;
import com.ram.gestionbadges.metier.BadgeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api")
public class BadgeController {

    @Autowired
    private BadgeService badgeService;


    @Autowired
    private UserRepository userRepository;

    // Test de connexion
    @GetMapping("/test")
    public ResponseEntity<String> testConnection() {
        return ResponseEntity.ok("✅ Connexion backend OK - " + LocalDateTime.now());
    }

    // Obtenir tous les badges
    @GetMapping("/badges")
    public ResponseEntity<List<Badge>> getAllBadges() {
        try {
            List<Badge> badges = badgeService.getAllBadges();
            return ResponseEntity.ok(badges);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // Obtenir un badge par ID
    @GetMapping("/badges/{id}")
    public ResponseEntity<Badge> getBadgeById(@PathVariable Long id) {
        try {
            Badge badge = badgeService.getBadgeById(id);
            if (badge != null) {
                return ResponseEntity.ok(badge);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/users/{userId}/badges")
    public ResponseEntity<Badge> createBadgeForUser(
            @PathVariable Long userId,
            @RequestBody Badge badge) {

        // Si nom est null, on lui donne une valeur par défaut
        if (badge.getNom() == null || badge.getNom().isEmpty()) {
            badge.setNom("Badge par défaut");
        }

        try {
            Badge createdBadge = badgeService.createBadgeForUser(userId, badge);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdBadge);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


    @PostMapping("/badges")
    public ResponseEntity<Badge> createBadge(@RequestBody Badge badge) {
        try {
            Badge createdBadge = badgeService.createBadge(badge);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdBadge);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/badges/{id}")
    public ResponseEntity<Badge> updateBadge(
            @PathVariable Long id,
            @RequestBody Badge badge) {
        try {
            Badge updatedBadge = badgeService.updateBadge(id, badge);
            if (updatedBadge != null) {
                return ResponseEntity.ok(updatedBadge);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }



    // Supprimer un badge
    @DeleteMapping("/badges/{id}")
    public ResponseEntity<Void> deleteBadge(@PathVariable Long id) {
        try {
            boolean deleted = badgeService.deleteBadge(id);
            if (deleted) {
                return ResponseEntity.noContent().build();
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/users/{userId}/badges")
    public ResponseEntity<List<Badge>> getBadgesByUser(@PathVariable Long userId) {
        try {
            List<Badge> badges = badgeService.getBadgesByUser(userId);
            return ResponseEntity.ok(badges);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    @GetMapping("/users/by-email/{email}/badges")
    public ResponseEntity<List<BadgeDTO>> getBadgesByEmail(@PathVariable String email) {
        User user = userRepository.findByEmail(email); // chercher par email
        if (user == null) {
            return ResponseEntity.notFound().build();
        }

        List<BadgeDTO> badges = user.getBadges().stream()
                .map(BadgeDTO::new)
                .collect(Collectors.toList());

        return ResponseEntity.ok(badges);
    }

}