package com.famille.poussin.model;

import jakarta.persistence.*;

@Entity
@Table(name = "stadeNourriture")
public class StadeNourriture {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idCategorie")
    private CategorieNourriture categorie;

    @Column(name = "nom")
    private String nom;

    public StadeNourriture() {}

    public StadeNourriture(CategorieNourriture categorie, String nom) {
        this.categorie = categorie;
        this.nom = nom;
    }

    public StadeNourriture(int id, CategorieNourriture categorie, String nom) {
        this.id = id;
        this.categorie = categorie;
        this.nom = nom;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public CategorieNourriture getCategorie() { return categorie; }
    public void setCategorie(CategorieNourriture categorie) { this.categorie = categorie; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
}
