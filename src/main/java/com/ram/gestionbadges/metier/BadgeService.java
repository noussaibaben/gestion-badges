package com.ram.gestionbadges.metier;

import com.ram.gestionbadges.dao.entities.Badge;
import com.ram.gestionbadges.dao.entities.User;
import com.ram.gestionbadges.dao.repositories.BadgeRepository;
import com.ram.gestionbadges.dao.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class BadgeService {

    @Autowired
    private BadgeRepository badgeRepository;

    @Autowired
    private UserRepository userRepository;

    /**
     * Récupérer tous les badges
     */
    public List<Badge> getAllBadges() {
        try {
            List<Badge> badges = badgeRepository.findAll();
            System.out.println("✅ Badges récupérés : " + badges.size());
            return badges;
        } catch (Exception e) {
            System.err.println("❌ Erreur lors de la récupération des badges : " + e.getMessage());
            throw new RuntimeException("Erreur lors de la récupération des badges", e);
        }
    }

    /**
     * Récupérer un badge par ID
     */
    public Badge getBadgeById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("L'ID du badge ne peut pas être null");
        }

        try {
            return badgeRepository.findById(id)
                    .map(badge -> {
                        System.out.println("✅ Badge trouvé : " + badge);
                        return badge;
                    })
                    .orElseGet(() -> {
                        System.out.println("⚠️ Badge non trouvé avec l'ID : " + id);
                        return null;
                    });
        } catch (Exception e) {
            System.err.println("❌ Erreur lors de la récupération du badge ID " + id + " : " + e.getMessage());
            throw new RuntimeException("Erreur lors de la récupération du badge", e);
        }
    }

    /**
     * Créer un badge pour un utilisateur
     */
    public Badge createBadgeForUser(Long userId, Badge badge) {
        if (userId == null) {
            throw new IllegalArgumentException("L'ID utilisateur ne peut pas être null");
        }
        if (badge == null) {
            throw new IllegalArgumentException("Le badge ne peut pas être null");
        }

        try {
            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé avec l'ID : " + userId));

            badge.setDateCreation(LocalDate.now());
            badge.setDateExpiration(LocalDate.now().plusYears(1));

            Badge savedBadge = badgeRepository.save(badge);
            System.out.println("✅ Badge créé : " + savedBadge);


            userRepository.save(user);
            System.out.println("✅ Badge associé à l'utilisateur : " + user.getId());

            return savedBadge;
        } catch (Exception e) {
            System.err.println("❌ Erreur lors de la création du badge pour l'utilisateur " + userId + " : " + e.getMessage());
            throw new RuntimeException("Erreur lors de la création du badge", e);
        }
    }

    /**
     * Mettre à jour un badge
     */
    public Badge updateBadge(Long id, Badge updatedBadge) {
        if (id == null || updatedBadge == null) {
            throw new IllegalArgumentException("L'ID ou le badge à mettre à jour ne peut pas être null");
        }

        try {
            Optional<Badge> existingBadgeOpt = badgeRepository.findById(id);
            if (existingBadgeOpt.isPresent()) {
                Badge existingBadge = existingBadgeOpt.get();

                if (updatedBadge.getNom() != null) existingBadge.setNom(updatedBadge.getNom());
                if (updatedBadge.getDescription() != null) existingBadge.setDescription(updatedBadge.getDescription());
                if (updatedBadge.getType() != null) existingBadge.setType(updatedBadge.getType());
                if (updatedBadge.getDateExpiration() != null) existingBadge.setDateExpiration(updatedBadge.getDateExpiration());

                Badge savedBadge = badgeRepository.save(existingBadge);
                System.out.println("✅ Badge mis à jour : " + savedBadge);
                return savedBadge;
            } else {
                System.out.println("⚠️ Badge non trouvé pour la mise à jour avec l'ID : " + id);
                return null;
            }
        } catch (Exception e) {
            System.err.println("❌ Erreur lors de la mise à jour du badge ID " + id + " : " + e.getMessage());
            throw new RuntimeException("Erreur lors de la mise à jour du badge", e);
        }
    }

    /**
     * Supprimer un badge
     */
    public boolean deleteBadge(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("L'ID du badge ne peut pas être null");
        }

        try {
            Optional<Badge> badgeOpt = badgeRepository.findById(id);
            if (badgeOpt.isPresent()) {
                Badge badge = badgeOpt.get();

                List<User> usersWithBadge = userRepository.findUsersByBadge(badge);

                for (User user : usersWithBadge) {

                    userRepository.save(user);
                }

                badgeRepository.deleteById(id);
                System.out.println("✅ Badge supprimé avec l'ID : " + id);
                return true;
            } else {
                System.out.println("⚠️ Badge non trouvé pour la suppression avec l'ID : " + id);
                return false;
            }
        } catch (Exception e) {
            System.err.println("❌ Erreur lors de la suppression du badge ID " + id + " : " + e.getMessage());
            throw new RuntimeException("Erreur lors de la suppression du badge", e);
        }
    }

    /**
     * Récupérer les badges d'un utilisateur
     */
    public List<Badge> getBadgesByUser(Long userId) {
        if (userId == null) {
            throw new IllegalArgumentException("L'ID utilisateur ne peut pas être null");
        }

        try {
            List<Badge> badges = badgeRepository.findByUsers_Id(userId);
            if (!badges.isEmpty()) {
                System.out.println("✅ Badges trouvés pour l'utilisateur " + userId + ": " + badges.size());
            } else {
                System.out.println("⚠️ Aucun badge trouvé pour l'utilisateur " + userId);
            }
            return badges;
        } catch (Exception e) {
            System.err.println("❌ Erreur lors de la récupération des badges pour l'utilisateur " + userId + " : " + e.getMessage());
            throw new RuntimeException("Erreur lors de la récupération des badges de l'utilisateur", e);
        }
    }


    /**
     * Vérifier si un badge existe
     */
    public boolean badgeExists(Long id) {
        return id != null && badgeRepository.existsById(id);
    }

    /**
     * Compter le nombre total de badges
     */
    public long countBadges() {
        try {
            long count = badgeRepository.count();
            System.out.println("✅ Nombre total de badges : " + count);
            return count;
        } catch (Exception e) {
            System.err.println("❌ Erreur lors du comptage des badges : " + e.getMessage());
            throw new RuntimeException("Erreur lors du comptage des badges", e);
        }
    }

    /**
     * Récupérer les badges qui expirent bientôt (dans les 30 jours)
     */
    public List<Badge> getBadgesExpiringSoon() {
        try {
            LocalDate thirtyDaysFromNow = LocalDate.now().plusDays(30);
            List<Badge> expiringBadges = badgeRepository.findByDateExpirationBefore(thirtyDaysFromNow);
            System.out.println("✅ Badges expirant bientôt : " + expiringBadges.size());
            return expiringBadges;
        } catch (Exception e) {
            System.err.println("❌ Erreur lors de la récupération des badges expirant : " + e.getMessage());
            throw new RuntimeException("Erreur lors de la récupération des badges expirant", e);
        }
    }
    public Badge createBadge(Badge badge) {
        // Validation des données obligatoires
        if (badge.getNom() == null || badge.getNom().trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom du badge est obligatoire");
        }

        // Définir des valeurs par défaut si nécessaire
        if (badge.getStatut() == null) {
            badge.setStatut("ACTIF");
        }
        if (badge.getType() == null) {
            badge.setType("STANDARD");
        }
        if (badge.getDateCreation() == null) {
            badge.setDateCreation(LocalDate.from(LocalDateTime.now()));
        }

        return badgeRepository.save(badge);
    }

}
