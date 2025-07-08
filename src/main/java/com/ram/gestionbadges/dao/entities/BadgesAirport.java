package com.ram.gestionbadges.dao.entities;

import jakarta.persistence.*;

@Entity
public class BadgesAirport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Badge badge;

    @ManyToOne
    private Airport airport;

    private String accessLevel;
}
