package com.ram.gestionbadges.dao.repositories;

import com.ram.gestionbadges.dao.entities.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {

    // Méthode pour trouver toutes les notifications d'un utilisateur
    List<Notification> findByUserId(Long userId);

    // CORRECTION: Utilisez le nom correct de la propriété 'isRead'
    List<Notification> findByUserIdAndIsReadFalse(Long userId);

    // Méthode pour trouver une notification par ID et User ID
    Optional<Notification> findByIdAndUserId(Long id, Long userId);
}