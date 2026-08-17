package com.famille.poussin.model;

import jakarta.persistence.*;

@Entity
@Table(name = "typeNourriture")
public class TypeNourriture {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "nom")
    private String nom;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idCategorie")
    private CategorieNourriture categorie;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idStade")
    private StadeNourriture stade;

    public TypeNourriture() {}

    public TypeNourriture(String nom, CategorieNourriture categorie, StadeNourriture stade) {
        this.nom = nom;
        this.categorie = categorie;
        this.stade = stade;
    }

    public TypeNourriture(int id, String nom, CategorieNourriture categorie, StadeNourriture stade) {
        this.id = id;
        this.nom = nom;
        this.categorie = categorie;
        this.stade = stade;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public CategorieNourriture getCategorie() { return categorie; }
    public void setCategorie(CategorieNourriture categorie) { this.categorie = categorie; }

    public StadeNourriture getStade() { return stade; }
    public void setStade(StadeNourriture stade) { this.stade = stade; }
}
