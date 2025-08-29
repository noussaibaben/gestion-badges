package com.ram.gestionbadges.metier;

import com.ram.gestionbadges.dao.entities.Notification;
import com.ram.gestionbadges.dao.repositories.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    // Nouvelle méthode pour récupérer toutes les notifications
    public List<Notification> getAllNotifications() {
        return notificationRepository.findAll(); // Retourne toutes les notifications
    }

    public List<Notification> getUserNotifications(Long userId) {
        return notificationRepository.findByUserId(userId);
    }

    // Marquer comme lu sans vérifier l'utilisateur
    public void markAsRead(Long notifId) {
        Optional<Notification> optionalNotification = notificationRepository.findById(notifId);

        if (optionalNotification.isPresent()) {
            Notification notification = optionalNotification.get();
            notification.setRead(true);
            notificationRepository.save(notification);
        } else {
            throw new RuntimeException("Notification non trouvée");
        }
    }

    // Méthode pour envoyer une notification
    public Notification sendNotification(Long userId, String message, String type) {
        Notification notification = new Notification();
        notification.setUserId(userId);
        notification.setMessage(message);
        notification.setType(type);
        notification.setRead(false);

        return notificationRepository.save(notification);
    }

    public Notification createNotification(Long userId, String title, String message, String type) {
        Notification notification = new Notification();
        notification.setUserId(userId);
        notification.setTitle(title);
        notification.setMessage(message);
        notification.setType(type);
        notification.setRead(false);

        return notificationRepository.save(notification);
    }

    // Notification pour nouvelle demande
    public Notification notifyNewDemand(Long userId, String demandType) {
        String title = "Nouvelle demande";
        String message = "Une nouvelle demande de " + demandType + " a été soumise";
        return createNotification(userId, title, message, "info");
    }

    // Notification pour demande approuvée
    public Notification notifyDemandApproved(Long userId, String demandType) {
        String title = "Demande approuvée";
        String message = "Votre demande de " + demandType + " a été approuvée";
        return createNotification(userId, title, message, "success");
    }

    // Notification pour demande rejetée
    public Notification notifyDemandRejected(Long userId, String demandType) {
        String title = "Demande rejetée";
        String message = "Votre demande de " + demandType + " a été rejetée";
        return createNotification(userId, title, message, "warning");
    }

    // Notification pour congé employé
    public Notification notifyEmployeeLeave(Long userId, String employeeName, String leaveType, String period) {
        String title = "Congé employé";
        String message = employeeName + " est en " + leaveType + " du " + period;
        return createNotification(userId, title, message, "info");
    }

    // Notification pour employé bloqué
    public Notification notifyEmployeeBlocked(Long userId, String employeeName, String utilisateurBloqué) {
        String title = "Employé bloqué";
        String message = employeeName + " a été bloqué";
        return createNotification(userId, title, message, "error");
    }

    // Notification pour employé débloqué
    public Notification notifyEmployeeUnblocked(Long userId, String employeeName) {
        String title = "Employé débloqué";
        String message = employeeName + " a été débloqué et peut à nouveau accéder au système";
        return createNotification(userId, title, message, "success");
    }

    // Notification pour badge expiré
    public Notification notifyBadgeExpired(Long userId, String badgeNumber) {
        String title = "Badge expiré";
        String message = "Le badge " + badgeNumber + " a expiré et doit être renouvelé";
        return createNotification(userId, title, message, "warning");
    }

}