package com.ram.gestionbadges.metier;

import com.ram.gestionbadges.dao.entities.Company;
import com.ram.gestionbadges.dao.repositories.CompanyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CompanyService {

    @Autowired
    private CompanyRepository companyRepository;

    public Company saveCompany(Company company) {
        return companyRepository.save(company);
    }

    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }

    public Optional<Company> getCompanyById(Long id) {
        return companyRepository.findById(id);
    }

    public Company updateCompany(Long id, Company companyDetails) {
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Company non trouvée"));

        company.setNom(companyDetails.getNom());
        company.setAdresse(companyDetails.getAdresse());
        company.setTelephone(companyDetails.getTelephone());

        return companyRepository.save(company);
    }

}
