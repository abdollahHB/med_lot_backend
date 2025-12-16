package com.example.demo.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("PharmacistHopital")
public class PharmacistHopital extends Utilisateur {

    private String nomHopital;

    public PharmacistHopital() { super(); }

    public PharmacistHopital(String nom, String prenom, String email, String motDePasse, String nomHopital) {
        super(nom, prenom, email, motDePasse);
        this.nomHopital = nomHopital;
    }

    public String getNomHopital() { return nomHopital; }
    public void setNomHopital(String nomHopital) { this.nomHopital = nomHopital; }
}