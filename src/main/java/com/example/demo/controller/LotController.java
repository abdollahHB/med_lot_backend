package com.example.demo.controller;

import com.example.demo.model.Lot;
import com.example.demo.service.LotService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lots")
public class LotController {

    private final LotService lotService;

    public LotController(LotService lotService) {
        this.lotService = lotService;
    }

    @PostMapping
    @PreAuthorize("hasRole('GROSSISTE')")
    public Lot createLot(@RequestParam Long medicamentId, @RequestParam Long grossisteId, @RequestParam int quantite) {
        return lotService.createLot(medicamentId, grossisteId, quantite);
    }

    @PutMapping("/{id}/reception")
    @PreAuthorize("hasRole('HOPITAL')")
    public Lot validateReception(@PathVariable Long id) {
        return lotService.validateReception(id);
    }

    @PutMapping("/{id}/retirer")
    @PreAuthorize("hasRole('PHARMACISTE')")
    public Lot retirerMedicament(@PathVariable Long id, @RequestParam int quantite) {
        return lotService.withdrawMedicament(id, quantite);
    }

    @GetMapping("/historique")
    @PreAuthorize("hasRole('HOPITAL')")
    public List<Lot> consulterHistorique() {
        return lotService.getAllLots();
    }
}