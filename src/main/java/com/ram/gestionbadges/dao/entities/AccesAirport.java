package com.ram.gestionbadges.dao.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ram.gestionbadges.dao.entities.Airport;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class AccesAirport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JsonIgnoreProperties("accesAirports")
    private Badge badge;

    @ManyToOne
    @JsonIgnoreProperties("accesAirports")
    private Airport airport;

    // Getters / Setters
}
