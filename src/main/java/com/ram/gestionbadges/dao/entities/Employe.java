package com.ram.gestionbadges.dao.entities;


import jakarta.persistence.*;

import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Entity
@DiscriminatorValue("EMPLOYEE")
public class Employe extends User {


    @Setter
    @Getter
    @OneToOne
    private Badge badge;

    @ManyToOne
    private Company company;

    @OneToMany(mappedBy = "employee")
    private List<Request> requests;
    private Status status;

}
