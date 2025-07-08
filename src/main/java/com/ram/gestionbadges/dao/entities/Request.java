package com.ram.gestionbadges.dao.entities;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Request {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type;
    private String status;
    private LocalDateTime createdAt;

    @ManyToOne
    private Employe employee;
    private RequStatus requStatus;

}

