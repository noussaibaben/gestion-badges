package com.ram.gestionbadges.dao.entities;


import jakarta.persistence.*;

@Entity
@DiscriminatorValue("ADMIN")
public class Admin extends User {

}
