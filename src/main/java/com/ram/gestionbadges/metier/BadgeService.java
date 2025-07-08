package com.ram.gestionbadges.metier;

import com.ram.gestionbadges.dao.entities.Badge;
import com.ram.gestionbadges.dao.entities.Employe;
import com.ram.gestionbadges.dao.repositories.BadgeRepository;
import com.ram.gestionbadges.dao.repositories.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BadgeService {

    @Autowired
    private BadgeRepository badgeRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    /**
     * Obtenir tous les badges
     */
    public List<Badge> getAllBadges() {
        return badgeRepository.findAll();
    }

    /**
     * Obtenir un badge par son ID
     */
    public Optional<Badge> getBadgeById(Long id) {
        return badgeRepository.findById(id);
    }

    /**
     * Créer un badge
     */
    public Badge createBadge(Badge badge) {
        return badgeRepository.save(badge);
    }

    /**
     * Supprimer un badge
     */
    public void deleteBadge(Long id) {
        badgeRepository.deleteById(id);
    }

    /**
     * Attribuer un badge à un employé
     */
    public Badge assignBadgeToEmployee(Long badgeId, Long employeeId) {
        Optional<Badge> optionalBadge = badgeRepository.findById(badgeId);
        Optional<Employe> optionalEmployee = employeeRepository.findById(employeeId);

        if (optionalBadge.isPresent() && optionalEmployee.isPresent()) {
            Badge badge = optionalBadge.get();
            Employe employee = optionalEmployee.get();

            badge.setEmployee(employee);
            employee.setBadge(badge);

            employeeRepository.save(employee); // enregistrer aussi l'employé
            return badgeRepository.save(badge);
        }

        throw new RuntimeException("Badge ou Employé introuvable");
    }
}
