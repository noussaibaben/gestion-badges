package com.ram.gestionbadges.presentation;

import com.ram.gestionbadges.dao.entities.Notification;
import com.ram.gestionbadges.metier.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    // Récupérer toutes les notifications (sans authentification)
    @GetMapping("/notifications")
    public ResponseEntity<List<Notification>> getAllNotifications() {
        try {
            // Modifiez cette méthode pour récupérer toutes les notifications
            // ou passez un ID utilisateur par défaut si nécessaire
            List<Notification> notifications = notificationService.getAllNotifications();
            return ResponseEntity.ok(notifications);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Récupérer les notifications d'un utilisateur spécifique (optionnel)
    @GetMapping("/notifications/user/{userId}")
    public ResponseEntity<List<Notification>> getUserNotifications(@PathVariable Long userId) {
        try {
            List<Notification> notifications = notificationService.getUserNotifications(userId);
            return ResponseEntity.ok(notifications);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Marquer une notification comme lue (sans vérification d'authentification)
    @PutMapping("/notifications/{notifId}/read")
    public ResponseEntity<Void> markNotificationAsRead(@PathVariable Long notifId) {
        try {
            notificationService.markAsRead(notifId);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

}