package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "lot_id")
    private Lot lot;

    @ManyToOne
    @JoinColumn(name = "utilisateur_id")
    private Utilisateur utilisateur;

    private int quantiteCommandee;
    private LocalDateTime dateCommande;
    private String status; // e.g., PENDING, APPROVED, etc.

    // Constructors, getters, setters
    public Commande() {}

    public Commande(Lot lot, Utilisateur utilisateur, int quantiteCommandee, LocalDateTime dateCommande, String status) {
        this.lot = lot;
        this.utilisateur = utilisateur;
        this.quantiteCommandee = quantiteCommandee;
        this.dateCommande = dateCommande;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Lot getLot() { return lot; }
    public void setLot(Lot lot) { this.lot = lot; }

    public Utilisateur getUtilisateur() { return utilisateur; }
    public void setUtilisateur(Utilisateur utilisateur) { this.utilisateur = utilisateur; }

    public int getQuantiteCommandee() { return quantiteCommandee; }
    public void setQuantiteCommandee(int quantiteCommandee) { this.quantiteCommandee = quantiteCommandee; }

    public LocalDateTime getDateCommande() { return dateCommande; }
    public void setDateCommande(LocalDateTime dateCommande) { this.dateCommande = dateCommande; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}