package com.ram.gestionbadges.metier;

import com.ram.gestionbadges.dao.entities.User;
import com.ram.gestionbadges.dao.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private NotificationService notificationService;

    public List<User> findAllActiveUsers() {
        return userRepository.findAllActive();
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id)
                .filter(user -> !user.isDeleted());
    }

    public User saveUser(User user) {
        logger.info("Saving user: {}", user.getEmail());
        return userRepository.save(user);
    }

    public void softDeleteUser(Long id) {
        Optional<User> userOpt = userRepository.findById(id);
        if(userOpt.isPresent()) {
            User user = userOpt.get();
            user.setDeleted(true);
            userRepository.save(user);
            logger.info("Soft deleted user id {}", id);
        } else {
            logger.warn("User id {} not found for deletion", id);
            throw new RuntimeException("User not found");
        }
    }

    // NOUVELLE MÉTHODE: Changer le statut d'un utilisateur
    public User updateUserStatus(Long userId, String newStatus) {
        Optional<User> userOpt = userRepository.findById(userId);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            String oldStatus = user.getStatut();
            user.setStatut(newStatus);

            User updatedUser = userRepository.save(user);

            // Générer une notification si le statut a changé
            if (!newStatus.equals(oldStatus)) {
                generateStatusNotification(user, newStatus);
            }

            return updatedUser;
        }
        throw new RuntimeException("Utilisateur non trouvé");
    }

    // Méthode pour générer les notifications en fonction du statut
    private void generateStatusNotification(User user, String status) {
        String userName = user.getNom() + " " + user.getPrenom();

        switch (status) {
            case "EN_CONGE":
                notificationService.notifyEmployeeLeave(
                        1L, // ID admin
                        userName,
                        "Congé",
                        "Statut modifié"
                );
                break;

            case "INACTIF":
                notificationService.notifyEmployeeBlocked(
                        1L, // ID admin
                        userName,
                        "Utilisateur bloqué"
                );
                break;

            case "ACTIF":
                // Si l'utilisateur était précédemment en congé ou bloqué
                notificationService.notifyEmployeeUnblocked(
                        1L, // ID admin
                        userName
                );
                break;
        }
    }

    public List<User> findByPrenomContaining(String prenom) {
        return userRepository.findByPrenomContainingIgnoreCase(prenom);
    }

    public List<User> searchUsers(String keyword) {
        return userRepository.searchUsers(keyword);
    }

    public List<User> searchUsersByAnyField(String keyword) {
        return userRepository.findByNomContainingIgnoreCaseOrPrenomContainingIgnoreCaseOrEmailContainingIgnoreCase(keyword, keyword, keyword);
    }
}