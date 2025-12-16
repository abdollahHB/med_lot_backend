package com.example.demo.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Medicament {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String description;
    private String code;

    @OneToMany(mappedBy = "medicament")
    private List<Lot> lots;

    // Constructors, getters, setters
    public Medicament() {}

    public Medicament(String nom, String description, String code) {
        this.nom = nom;
        this.description = description;
        this.code = code;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public List<Lot> getLots() { return lots; }
    public void setLots(List<Lot> lots) { this.lots = lots; }
}