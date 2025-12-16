package com.example.demo.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("Infirmier")
public class Infirmier extends Utilisateur {

    private String numeroLicence;

    public Infirmier() { super(); }

    public Infirmier(String nom, String prenom, String email, String motDePasse, String numeroLicence) {
        super(nom, prenom, email, motDePasse);
        this.numeroLicence = numeroLicence;
    }

    public String getNumeroLicence() { return numeroLicence; }
    public void setNumeroLicence(String numeroLicence) { this.numeroLicence = numeroLicence; }
}