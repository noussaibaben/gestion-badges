package com.ram.gestionbadges.metier;

import com.ram.gestionbadges.dao.entities.Employe;
import com.ram.gestionbadges.dao.repositories.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public List<Employe> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public Optional<Employe> getEmployeeById(Long id) {
        return employeeRepository.findById(id);
    }

    public Employe createEmployee(Employe employee) {
        return employeeRepository.save(employee);
    }

    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }
}
