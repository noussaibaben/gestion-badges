package com.ram.gestionbadges.dao.entities;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Airport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String location;

    @OneToMany(mappedBy = "airport")
    private List<Badge> badges;
}
