package com.ram.gestionbadges.dao.repositories;

import com.ram.gestionbadges.dao.entities.Request;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RequestRepository extends JpaRepository<Request, Long> {
    List<Request> findByEmployeeId(Long employeeId);
}
