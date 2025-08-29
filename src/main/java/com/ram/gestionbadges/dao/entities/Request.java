package com.ram.gestionbadges.dao.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Request {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type;
    private String statut;
    private LocalDate dateSoumission = LocalDate.now(); // Auto-initialisation

    private String title;
    private String description;
    private String priority;

    @ManyToOne
    private User user;

    // Constructeur pour faciliter la création
    public Request(String type, String title, String description, String priority, String statut, User user) {
        this.type = type;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.statut = statut;
        this.user = user;
        this.dateSoumission = LocalDate.now();
    }
}