package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
public class Lot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "medicament_id")
    private Medicament medicament;

    @ManyToOne
    @JoinColumn(name = "grossiste_id")
    private Grossiste grossiste;

    private int quantite;
    private LocalDateTime dateCreation;
    private boolean valide;

    @OneToMany(mappedBy = "lot")
    private List<Commande> commandes;

    // Constructors, getters, setters
    public Lot() {}

    public Lot(Medicament medicament, Grossiste grossiste, int quantite, LocalDateTime dateCreation, boolean valide) {
        this.medicament = medicament;
        this.grossiste = grossiste;
        this.quantite = quantite;
        this.dateCreation = dateCreation;
        this.valide = valide;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Medicament getMedicament() { return medicament; }
    public void setMedicament(Medicament medicament) { this.medicament = medicament; }

    public Grossiste getGrossiste() { return grossiste; }
    public void setGrossiste(Grossiste grossiste) { this.grossiste = grossiste; }

    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { this.quantite = quantite; }

    public LocalDateTime getDateCreation() { return dateCreation; }
    public void setDateCreation(LocalDateTime dateCreation) { this.dateCreation = dateCreation; }

    public boolean isValide() { return valide; }
    public void setValide(boolean valide) { this.valide = valide; }

    public List<Commande> getCommandes() { return commandes; }
    public void setCommandes(List<Commande> commandes) { this.commandes = commandes; }
}