package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.OneToMany;
import java.util.List;

@Entity
@DiscriminatorValue("Grossiste")
public class Grossiste extends Utilisateur {

    private String nomEntreprise;

    @OneToMany(mappedBy = "grossiste")
    private List<Lot> lots;

    public Grossiste() { super(); }

    public Grossiste(String nom, String prenom, String email, String motDePasse, String nomEntreprise) {
        super(nom, prenom, email, motDePasse);
        this.nomEntreprise = nomEntreprise;
    }

    public String getNomEntreprise() { return nomEntreprise; }
    public void setNomEntreprise(String nomEntreprise) { this.nomEntreprise = nomEntreprise; }

    public List<Lot> getLots() { return lots; }
    public void setLots(List<Lot> lots) { this.lots = lots; }
}