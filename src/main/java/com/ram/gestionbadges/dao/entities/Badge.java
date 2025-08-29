package com.ram.gestionbadges.dao.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.ToString;

import java.time.LocalDate;
import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "badges")
public class Badge {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonProperty("title")
    private String nom;

    @Column(length = 500)
    private String description;

    private String type;
    private String statut;
    private LocalDate dateCreation;
    private LocalDate dateExpiration;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id")
    private Company company;

    // Correction: Utiliser @JsonBackReference pour éviter la récursion infinie
    @ManyToMany(mappedBy = "badges", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<User> users;

    @OneToMany(mappedBy = "badge", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<AccesAirport> accesAirports;

    // Méthodes utilitaires
    public boolean isExpired() {
        return LocalDate.now().isAfter(dateExpiration);
    }

    public boolean isExpiringSoon(int days) {
        return LocalDate.now().plusDays(days).isAfter(dateExpiration);
    }

    public long getDaysUntilExpiration() {
        return LocalDate.now().until(dateExpiration).getDays();
    }

    public Badge(String nom, String description, String type, String statut, Company company) {
        this.nom = nom;
        this.description = description;
        this.type = type;
        this.statut = statut;
        this.company = company;
        this.dateCreation = LocalDate.now();
        this.dateExpiration = LocalDate.now().plusYears(1);
    }

    @Transient
    @JsonProperty("owners")
    public String getOwnerNames() {
        if (users == null || users.isEmpty()) return null;
        return users.stream()
                .map(u -> u.getNom() + " " + u.getPrenom())
                .reduce((a, b) -> a + ", " + b)
                .orElse(null);
    }
}