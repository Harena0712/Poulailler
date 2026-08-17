package com.famille.poussin.model;

import jakarta.persistence.*;

@Entity
@Table(name = "statutLot")
public class StatutLot {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "libelle")
    private String libelle;


    public StatutLot() {}

    public StatutLot(String libelle) {
        this.libelle = libelle;
    }

    public StatutLot(int id, String libelle) {
        this.id = id;
        this.libelle = libelle;
    }


    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getLibelle() {
        return libelle;
    }
    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

}
