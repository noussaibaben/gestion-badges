package com.ram.gestionbadges.dao.repositories;

import com.ram.gestionbadges.dao.entities.Badge;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BadgeRepository extends JpaRepository<Badge, Long> {
    Badge findByBadgeNumber(String badgeNumber);

}
