package com.example.demo.service;

import com.example.demo.model.Commande;
import com.example.demo.model.Lot;
import com.example.demo.model.Utilisateur;
import com.example.demo.repository.CommandeRepository;
import com.example.demo.repository.LotRepository;
import com.example.demo.repository.UtilisateurRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CommandeService {

    private final CommandeRepository commandeRepository;
    private final LotRepository lotRepository;
    private final UtilisateurRepository utilisateurRepository;

    public CommandeService(CommandeRepository commandeRepository, LotRepository lotRepository, UtilisateurRepository utilisateurRepository) {
        this.commandeRepository = commandeRepository;
        this.lotRepository = lotRepository;
        this.utilisateurRepository = utilisateurRepository;
    }

    public Commande createCommande(Long lotId, String email, int quantite) {
        Lot lot = lotRepository.findById(lotId).orElseThrow();
        Utilisateur utilisateur = utilisateurRepository.findByEmail(email).orElseThrow();
        Commande commande = new Commande(lot, utilisateur, quantite, LocalDateTime.now(), "PENDING");
        return commandeRepository.save(commande);
    }

    public List<Commande> getHistorique(String email) {
        Utilisateur utilisateur = utilisateurRepository.findByEmail(email).orElseThrow();
        return utilisateur.getCommandes();
    }

    public List<Commande> getAllCommandes() {
        return commandeRepository.findAll();
    }
}