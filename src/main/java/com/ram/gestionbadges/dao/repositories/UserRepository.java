package com.ram.gestionbadges.dao.repositories;

import com.ram.gestionbadges.dao.entities.Badge;
import com.ram.gestionbadges.dao.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    List<User> findByPrenomContainingIgnoreCase(String prenom);

    List<User> findByNomContainingIgnoreCase(String nom);

    List<User> findByEmailContainingIgnoreCase(String email);
    List<User> findByBadges(Badge badge);

    @Query("SELECT u FROM User u WHERE " +
            "LOWER(u.nom) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(u.prenom) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(u.email) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "CAST(u.id AS string) LIKE %:keyword%")
    List<User> searchUsers(String keyword);

    List<User> findByNomContainingIgnoreCaseOrPrenomContainingIgnoreCaseOrEmailContainingIgnoreCase(String nom, String prenom, String email);

    @Query("SELECT u FROM User u WHERE u.isDeleted = false")
    List<User> findAllActiveUsers();
    @Query("SELECT u FROM User u WHERE u.isDeleted = false")
    List<User> findAllActive();
    User findByNom(String username);
    @Query("SELECT u FROM User u JOIN u.badges b WHERE b = :badge")
    List<User> findUsersByBadge(@Param("badge") Badge badge);



    User findByEmail(String email);





}