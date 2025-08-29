package com.ram.gestionbadges.dao.entities;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String action;
    private LocalDateTime date;

    @ManyToOne
    private User user;

    // Getters / Setters
}
