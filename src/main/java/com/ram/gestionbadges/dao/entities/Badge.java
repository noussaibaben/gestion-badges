package com.ram.gestionbadges.dao.entities;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Setter
@Entity

public class Badge {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String badgeNumber;
    private String type;

    @Getter
    @OneToOne(mappedBy = "badge")
    private Employe employee;

    @JsonIgnore
    @ManyToOne
    private Airport airport;

    private LocalDate issuedDate ;
    private LocalDate expiryDate ;


}
