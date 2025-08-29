package com.ram.gestionbadges.dao.repositories;

import com.ram.gestionbadges.dao.entities.Badge;
import com.ram.gestionbadges.dao.entities.Company;
import com.ram.gestionbadges.dao.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface BadgeRepository extends JpaRepository<Badge, Long> {

    // Méthodes pour la gestion des expirations
    List<Badge> findByDateExpirationBefore(LocalDate date);

    @Query("SELECT b FROM Badge b WHERE b.dateExpiration BETWEEN :startDate AND :endDate")
    List<Badge> findByDateExpirationBetween(@Param("startDate") LocalDate startDate,
                                            @Param("endDate") LocalDate endDate);

    // Méthodes de recherche par statut
    List<Badge> findByStatut(String statut);

    List<Badge> findByType(String type);

    List<Badge> findByStatutAndType(String statut, String type);

    // Méthodes de recherche par utilisateur (ManyToMany)
    List<Badge> findByUsers_Id(Long userId);
    boolean existsByUsers(User user);

    // Méthodes de recherche par company
    List<Badge> findByCompany(Company company);

    List<Badge> findByCompanyId(Long companyId);

    // Méthodes de recherche par nom
    List<Badge> findByNomContainingIgnoreCase(String nom);

    Optional<Badge> findByNom(String nom);

    // Méthodes combinées
    @Query("SELECT b FROM Badge b WHERE b.statut = :statut AND b.dateExpiration > :currentDate")
    List<Badge> findActiveByStatut(@Param("statut") String statut,
                                   @Param("currentDate") LocalDate currentDate);

    // Badges actifs (non expirés)
    @Query("SELECT b FROM Badge b WHERE b.dateExpiration > :currentDate")
    List<Badge> findActiveBadges(@Param("currentDate") LocalDate currentDate);

    // Badges expirés
    @Query("SELECT b FROM Badge b WHERE b.dateExpiration <= :currentDate")
    List<Badge> findExpiredBadges(@Param("currentDate") LocalDate currentDate);

    // Compter les badges par statut
    long countByStatut(String statut);

    long countByType(String type);

    long countByCompany(Company company);

    // Badges créés dans une période
    @Query("SELECT b FROM Badge b WHERE b.dateCreation BETWEEN :startDate AND :endDate")
    List<Badge> findByDateCreationBetween(@Param("startDate") LocalDate startDate,
                                          @Param("endDate") LocalDate endDate);

    // Vérifier l'existence
    boolean existsByNom(String nom);

    // Méthodes pour les statistiques
    @Query("SELECT COUNT(b) FROM Badge b WHERE b.dateExpiration > :currentDate")
    long countActiveBadges(@Param("currentDate") LocalDate currentDate);

    @Query("SELECT COUNT(b) FROM Badge b WHERE b.dateExpiration <= :currentDate")
    long countExpiredBadges(@Param("currentDate") LocalDate currentDate);

    @Query("SELECT b.type, COUNT(b) FROM Badge b GROUP BY b.type")
    List<Object[]> countBadgesByType();

    @Query("SELECT b.statut, COUNT(b) FROM Badge b GROUP BY b.statut")
    List<Object[]> countBadgesByStatut();
}
