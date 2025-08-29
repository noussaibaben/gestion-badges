package com.ram.gestionbadges.presentation;

import com.ram.gestionbadges.dao.entities.Pays;
import com.ram.gestionbadges.metier.PaysService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pays")
public class PaysController {

    private final PaysService paysService;

    public PaysController(PaysService paysService) {
        this.paysService = paysService;
    }

    @GetMapping
    public List<Pays> getAll() {
        return paysService.getAll();
    }

    @PostMapping
    public Pays add(@RequestBody Pays pays) {
        return paysService.save(pays);
    }
}
