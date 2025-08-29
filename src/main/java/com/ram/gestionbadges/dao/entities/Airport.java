package com.ram.gestionbadges.dao.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class Airport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String localisation;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "pays_id")
    private Pays pays;

    @OneToMany(mappedBy = "airport")
    @JsonIgnore
    private List<AccesAirport> accesAirports;

    @Override
    public String toString() {
        return "Airport{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", localisation='" + localisation + '\'' +
                ", pays=" + (pays != null ? pays.getNom() : "null") +
                '}';
    }
}