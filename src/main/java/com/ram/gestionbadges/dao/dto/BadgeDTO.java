package com.ram.gestionbadges.dao.dto;

import com.ram.gestionbadges.dao.entities.Badge;

public class BadgeDTO {
    private Long id;
    private String name;
    private String companyName;

    public BadgeDTO(Badge badge) {
        this.id = badge.getId();
        this.name = badge.getNom();
        this.companyName = badge.getCompany() != null ? badge.getCompany().getNom() : null;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getCompanyName() { return companyName; }
}
