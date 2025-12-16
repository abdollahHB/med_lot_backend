package com.example.demo.service;

import com.example.demo.model.Grossiste;
import com.example.demo.model.Lot;
import com.example.demo.model.Medicament;
import com.example.demo.repository.GrossisteRepository;
import com.example.demo.repository.LotRepository;
import com.example.demo.repository.MedicamentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class LotService {

    private final LotRepository lotRepository;
    private final MedicamentRepository medicamentRepository;
    private final GrossisteRepository grossisteRepository;

    public LotService(LotRepository lotRepository, MedicamentRepository medicamentRepository, GrossisteRepository grossisteRepository) {
        this.lotRepository = lotRepository;
        this.medicamentRepository = medicamentRepository;
        this.grossisteRepository = grossisteRepository;
    }

    public Lot createLot(Long medicamentId, Long grossisteId, int quantite) {
        Medicament medicament = medicamentRepository.findById(medicamentId).orElseThrow();
        Grossiste grossiste = grossisteRepository.findById(grossisteId).orElseThrow();
        Lot lot = new Lot(medicament, grossiste, quantite, LocalDateTime.now(), false);
        return lotRepository.save(lot);
    }

    public Lot validateReception(Long lotId) {
        Lot lot = lotRepository.findById(lotId).orElseThrow();
        lot.setValide(true);
        return lotRepository.save(lot);
    }

    public Lot withdrawMedicament(Long lotId, int quantite) {
        Lot lot = lotRepository.findById(lotId).orElseThrow();
        if (lot.getQuantite() >= quantite) {
            lot.setQuantite(lot.getQuantite() - quantite);
            return lotRepository.save(lot);
        } else {
            throw new RuntimeException("Insufficient quantity");
        }
    }

    public List<Lot> getAllLots() {
        return lotRepository.findAll();
    }
}