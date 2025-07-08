package com.ram.gestionbadges.dao.repositories;

import com.ram.gestionbadges.dao.entities.Employe;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employe, Long> {
    List<Employe> findByCompanyId(Long companyId);
}
