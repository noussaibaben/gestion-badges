package com.ram.gestionbadges.dao.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@Entity
@Table(name = "user") // Ajouter explicitement le nom de table
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String prenom;
    private String email;
    private String statut;//ACTIF - BLOCKED - EN_CONGE - EN_FORMATION

    @Enumerated(EnumType.STRING)
    private Role role;

    private String password;

    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company;

    // Correction importante: Utiliser @JsonManagedReference pour éviter la récursion infinie
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "user_badges",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "badge_id")
    )
    @JsonIgnore
    private List<Badge> badges;

    private boolean isDeleted = false;
}