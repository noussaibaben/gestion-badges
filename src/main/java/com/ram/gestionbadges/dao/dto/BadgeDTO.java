package com.ram.gestionbadges.dao.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class BadgeDTO {
    private String badgeNumber;
    private String type;
    private LocalDate issuedDate;
    private LocalDate expiryDate;
    private Long airportId;
}
