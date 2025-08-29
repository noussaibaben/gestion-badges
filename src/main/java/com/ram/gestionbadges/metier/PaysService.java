package com.ram.gestionbadges.metier;

import com.ram.gestionbadges.dao.entities.Pays;
import com.ram.gestionbadges.dao.entities.Pays;
import com.ram.gestionbadges.dao.repositories.PaysRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaysService {

    private final PaysRepository paysRepository;

    public PaysService(PaysRepository paysRepository) {
        this.paysRepository = paysRepository;
    }

    // Récupérer tous les pays
    public List<Pays> getAll() {
        return paysRepository.findAll();
    }

    // Ajouter un pays
    public Pays save(Pays pays) {
        return paysRepository.save(pays);
    }

    // Récupérer un pays par ID (optionnel)
    public Pays getById(Long id) {
        return paysRepository.findById(id).orElse(null);
    }

    // Supprimer un pays par ID (optionnel)
    public void deleteById(Long id) {
        paysRepository.deleteById(id);
    }
}
