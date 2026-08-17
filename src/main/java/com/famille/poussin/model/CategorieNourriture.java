package com.famille.poussin.model;

import jakarta.persistence.*;

@Entity
@Table(name = "categorieNourriture")
public class CategorieNourriture {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "nom")
    private String nom;

    @Column(name = "utiliseStades")
    private boolean utiliseStades;

    public CategorieNourriture() {}

    public CategorieNourriture(String nom, boolean utiliseStades) {
        this.nom = nom;
        this.utiliseStades = utiliseStades;
    }

    public CategorieNourriture(int id, String nom, boolean utiliseStades) {
        this.id = id;
        this.nom = nom;
        this.utiliseStades = utiliseStades;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public boolean isUtiliseStades() { return utiliseStades; }
    public void setUtiliseStades(boolean utiliseStades) { this.utiliseStades = utiliseStades; }
}
